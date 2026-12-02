package com.hammad.redmagictweaks.xposed;

import android.content.Context;
import com.hammad.redmagictweaks.Features;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;

/** One-shot diagnostic of the Game Space / Game Assist plugin catalogue on the running firmware. */
final class GsProbe {
    private GsProbe() {}
    private static final Set<String> STARTED = Collections.synchronizedSet(new LinkedHashSet<String>());
    private static final Set<String> SEEN = Collections.synchronizedSet(new LinkedHashSet<String>());
    private static final AtomicInteger LINES = new AtomicInteger();
    private static final int MAX_LINES = 900;
    private static final String[] TARGETS = {
        "cn.nubia.gamelauncher.gamecontrolpanel.config.PluginConfig",
        "cn.nubia.gameassist.plugin.config.PluginConfig"
    };

    static void start(final String tag, final ClassLoader cl, Context context) {
        if (!Cfg.on(Features.GAME_EQ_ANY) || !STARTED.add(tag)) return;
        final Context app = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        Thread t = new Thread(() -> {
            try { probe(tag, cl, app); }
            catch (Throwable e) { Lx.e("Probe: " + tag + " failed", e); }
        }, "rmt-gsprobe");
        t.setDaemon(true);
        try { t.start(); } catch (Throwable e) { Lx.e("Probe: no thread", e); }
    }

    private static void probe(String tag, ClassLoader cl, Context app) {
        Lx.i("Probe: " + tag + " start, app=" + app.getPackageName());
        for (String name : TARGETS) {
            Class<?> c = cls(cl, name);
            if (c == null) continue;
            dump(c);
            hookLists(c);
        }
    }

    private static void dump(Class<?> c) {
        StringBuilder b = new StringBuilder("Probe: ").append(c.getName()).append(" {");
        int n = 0;
        for (Field f : c.getDeclaredFields()) {
            if (f.isSynthetic()) continue;
            if (n++ == 48) { b.append(" ..."); break; }
            b.append(Modifier.isStatic(f.getModifiers()) ? " static" : " ")
             .append(simple(f.getType())).append(' ').append(f.getName()).append(';');
        }
        line(b.append(" }").toString());
        for (Method m : c.getDeclaredMethods()) {
            if (m.isSynthetic() || m.isBridge()) continue;
            line("Probe:   " + (Modifier.isStatic(m.getModifiers()) ? "static " : "") + simple(m.getReturnType())
                    + " " + m.getName() + "(" + params(m.getParameterTypes()) + ")");
        }
        for (Field f : c.getDeclaredFields()) {
            if (!Modifier.isStatic(f.getModifiers()) || f.isSynthetic()) continue;
            Class<?> t = f.getType();
            boolean interesting = t == String.class || t == String[].class || List.class.isAssignableFrom(t)
                    || java.util.Collection.class.isAssignableFrom(t) || java.util.Map.class.isAssignableFrom(t);
            if (!interesting) continue;
            try {
                f.setAccessible(true);
                Object v = f.get(null);
                if (v != null) line("Probe:   " + f.getName() + " = " + cut(String.valueOf(v), 1800));
            } catch (Throwable ignored) { }
        }
    }

    private static void hookLists(final Class<?> c) {
        for (final Method m : c.getDeclaredMethods()) {
            if (m.isSynthetic() || m.isBridge()) continue;
            Class<?> r = m.getReturnType();
            if (r != String[].class && !List.class.isAssignableFrom(r)
                    && !java.util.Collection.class.isAssignableFrom(r) && !java.util.Map.class.isAssignableFrom(r)) continue;
            Class<?>[] p = m.getParameterTypes();
            if (p.length > 3) continue;
            boolean ok = true;
            for (Class<?> t : p) if (t != String.class && t != Context.class && t != boolean.class && t != int.class) { ok = false; break; }
            if (!ok) continue;
            try {
                XposedBridge.hookMethod(m, new XC_MethodHook() {
                    @Override protected void afterHookedMethod(MethodHookParam a) {
                        if (!Cfg.on(Features.GAME_EQ_ANY)) return;
                        String v = summary(a.getResult());
                        if (v != null) line("Probe: " + c.getSimpleName() + "#" + m.getName() + "(" + args(a.args) + ") => " + v
                                + " from " + callers());
                    }
                });
            } catch (Throwable ignored) { }
        }
    }

    private static Class<?> cls(ClassLoader cl, String name) {
        try { return de.robv.android.xposed.XposedHelpers.findClassIfExists(name, cl); } catch (Throwable t) { return null; }
    }
    private static String summary(Object o) {
        if (o == null) return null;
        if (o instanceof String[]) {
            String[] a = (String[]) o; StringBuilder b = new StringBuilder("[").append(a.length).append("] ");
            for (int i = 0; i < a.length && i < 40; i++) b.append(a[i]).append(' ');
            return cut(b.toString(), 700);
        }
        if (o instanceof java.util.Collection) {
            java.util.Collection<?> a = (java.util.Collection<?>) o; StringBuilder b = new StringBuilder("[").append(a.size()).append("] ");
            int i = 0; for (Object x : a) { if (i++ >= 40) break; b.append(String.valueOf(x)).append(' '); }
            return cut(b.toString(), 700);
        }
        if (o instanceof java.util.Map) {
            java.util.Map<?, ?> a = (java.util.Map<?, ?>) o; StringBuilder b = new StringBuilder("[").append(a.size()).append("] ");
            int i = 0; for (java.util.Map.Entry<?, ?> e : a.entrySet()) { if (i++ >= 12) break; b.append(e.getKey()).append('=').append(e.getValue()).append(' '); }
            return cut(b.toString(), 700);
        }
        return null;
    }
    private static String callers() {
        StackTraceElement[] st = new Throwable().getStackTrace(); StringBuilder b = new StringBuilder(); int n = 0;
        for (StackTraceElement e : st) {
            String c = e.getClassName();
            if (c.startsWith("com.hammad.redmagictweaks") || c.startsWith("de.robv.") || c.startsWith("java.lang.reflect") || c.startsWith("android.os.")) continue;
            b.append(n++ == 0 ? "" : " <- ").append(c).append('#').append(e.getMethodName());
            if (n >= 3) break;
        }
        return b.toString();
    }
    private static void line(String s) {
        if (LINES.get() >= MAX_LINES || !SEEN.add(s)) return;
        LINES.incrementAndGet();
        Lx.i(s);
    }
    private static String params(Class<?>[] p) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < p.length; i++) { if (i > 0) b.append(','); b.append(simple(p[i])); }
        return b.toString();
    }
    private static String args(Object[] a) {
        if (a == null) return "";
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < a.length; i++) { if (i > 0) b.append(','); b.append(cut(String.valueOf(a[i]), 60)); }
        return b.toString();
    }
    private static String simple(Class<?> t) {
        if (t.isArray()) return simple(t.getComponentType()) + "[]";
        String n = t.getName(); return n.startsWith("android.") || n.startsWith("java.") ? t.getSimpleName() : n;
    }
    private static String cut(String s, int max) {
        if (s == null) return "null"; s = s.replace('\n', ' ');
        return s.length() <= max ? s : s.substring(0, max) + "...";
    }
}
