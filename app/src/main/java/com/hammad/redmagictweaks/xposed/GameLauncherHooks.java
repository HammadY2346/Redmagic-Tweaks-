package com.hammad.redmagictweaks.xposed;

import android.content.ContentResolver;
import android.content.Context;

import com.hammad.redmagictweaks.Features;

import de.robv.android.xposed.XC_MethodHook;

/** cn.nubia.gamelauncher — Game Space, trigger-key (TGK) mapping. */
final class GameLauncherHooks {
    private GameLauncherHooks() {}

    private static final String GFAV = "cn.nubia.gamelauncher.gamecontrolpanel.GameFunctionAllocationView";

    static void install(ClassLoader cl) {
        Class<?> tgk = H.cls(cl, "cn.nubia.tgk.TgkHelper");
        if (tgk != null) {
            H.constant(tgk, "disableTgkFunction", boolean.class, H.types(String.class), false, () -> Cfg.on(Features.GAME_TGK_ALL));
            H.constant(tgk, "getTgkDisableOpt", int.class, H.types(ContentResolver.class, String.class), 0, () -> Cfg.on(Features.GAME_TGK_ALL));
        }
        pluginEverywhere(cl);
        Class<?> pc = H.cls(cl, "cn.nubia.gamelauncher.gamecontrolpanel.config.PluginConfig");
        if (pc != null) {
            H.hook(H.find(pc, "getBlackList", Context.class, String.class), new XC_MethodHook() {
                @Override protected void afterHookedMethod(MethodHookParam p) {
                    if (Cfg.on(Features.GAME_TGK_ALL)) p.setResult(new String[0]);
                }
            });
        }
        Class<?> view = H.cls(cl, GFAV);
        if (view != null) installRedMagicTime(view);
        Lx.i("GameLauncher: hooks ready");
    }

    /**
     * Game Space filters its in-game plugin list by supported game and region. This first pass adds the verified
     * Equalizer ID and makes plugin eligibility checks succeed; GsProbe records the rest of the firmware catalogue.
     */
    private static void pluginEverywhere(ClassLoader cl) {
        Class<?> pc = H.cls(cl, "cn.nubia.gamelauncher.gamecontrolpanel.config.PluginConfig");
        if (pc == null) return;
        final java.util.Set<String> logged = java.util.Collections.synchronizedSet(new java.util.HashSet<String>());
        XC_MethodHook yes = new XC_MethodHook() {
            @Override protected void beforeHookedMethod(MethodHookParam p) {
                if (!Cfg.on(Features.GAME_EQ_ANY)) return;
                String plugin = p.args.length > 1 && p.args[1] instanceof String ? (String) p.args[1] : "?";
                String pkg = p.args.length > 2 && p.args[2] instanceof String ? (String) p.args[2] : null;
                if (logged.add(plugin + "|" + pkg))
                    Lx.i("GameSpace: plugin " + plugin + (pkg == null ? "" : " for " + pkg) + " -> on");
                p.setResult(true);
            }
        };
        int n = 0;
        if (H.hook(H.resolveAny(pc, boolean.class, H.types(Context.class, String.class), "isPluginEnable"), yes)) n++;
        if (H.hook(H.resolveAny(pc, boolean.class, H.types(Context.class, String.class, String.class), "isPluginEnable"), yes)) n++;
        if (H.hook(H.resolveAny(pc, boolean.class, H.types(Context.class, String.class, String.class, boolean.class), "isPluginEnable"), yes)) n++;
        Lx.i("GameLauncher: plugin eligibility hooks " + n + "/3");

        final Class<?> config = pc;
        H.hook(H.resolveAny(pc, java.util.List.class, H.types(Context.class, String.class), "getPluginList"), new XC_MethodHook() {
            private final java.util.Set<String> listLogged = java.util.Collections.synchronizedSet(new java.util.HashSet<String>());
            @Override protected void afterHookedMethod(MethodHookParam p) {
                if (!Cfg.on(Features.GAME_EQ_ANY)) return;
                Object r = p.getResult();
                if (!(r instanceof java.util.List)) return;
                java.util.List<String> add = Eq.withEq((java.util.List<?>) r, config);
                if (add == null) return;
                p.setResult(add);
                String pkg = p.args.length > 1 && p.args[1] instanceof String ? (String) p.args[1] : "?";
                if (listLogged.add(pkg))
                    Lx.i("GameSpace: plugin list + Equalizer for " + pkg + " (" + ((java.util.List<?>) r).size() + " -> " + add.size() + ")");
            }
        });
        H.hook(H.find(pc, "getBlackList", Context.class, String.class), new XC_MethodHook() {
            @Override protected void afterHookedMethod(MethodHookParam p) {
                if (!Cfg.on(Features.GAME_EQ_ANY)) return;
                if (p.args.length > 1 && p.args[1] instanceof String && Eq.isEq((String) p.args[1]))
                    p.setResult(new String[0]);
            }
        });
    }

    /**
     * RedMagic Time (auto-record) in the Game Space panel. Stock behaviour: in Diablo mode
     * (performance_mode_value == 4) the panel greys the RedMagic Time controls (updateUI(true)) and the
     * performance-mode switch calls disable/enableRedMagicTime by itself. With GAME_KEEP_RMTIME:
     *  - updateUI(true) becomes updateUI(false) while in Diablo mode, so the controls stay usable;
     *  - automatic disable/enableRedMagicTime calls are dropped (the user's own tap still works);
     *  - the user's choice is remembered per game (setChoiceGameSettings) and restored in initView,
     *    because the stock code re-derives it from the performance mode.
     */
    private static void installRedMagicTime(final Class<?> view) {
        XC_MethodHook blockAuto = new XC_MethodHook() {
            @Override protected void beforeHookedMethod(MethodHookParam p) {
                if (!Cfg.on(Features.GAME_KEEP_RMTIME)) return;
                if (!H.calledFromPrefix(GFAV + "$")) {
                    Lx.i("GameSpace: blocked automatic " + p.method.getName());
                    p.setResult(null);
                }
            }
        };
        H.hook(H.find(view, "disableRedMagicTime"), blockAuto);
        H.hook(H.find(view, "enableRedMagicTime"), blockAuto);

        H.hook(H.find(view, "updateUI", boolean.class), new XC_MethodHook() {
            @Override protected void beforeHookedMethod(MethodHookParam p) {
                if (!Cfg.on(Features.GAME_KEEP_RMTIME) || !Boolean.TRUE.equals(p.args[0])) return;
                if (perfMode(p.thisObject) == 4) { p.args[0] = false; Lx.i("GameSpace: RedMagic Time controls kept enabled in Diablo mode"); }
            }
        });

        H.hook(H.find(view, "setChoiceGameSettings", boolean.class), new XC_MethodHook() {
            @Override protected void afterHookedMethod(MethodHookParam p) {
                if (!Cfg.on(Features.GAME_KEEP_RMTIME)) return;
                Context c = ctx(p.thisObject);
                String pkg = str(p.thisObject, "mCurrentPackageName");
                if (c == null || pkg == null) return;
                c.getSharedPreferences(PREFS, 0).edit().putBoolean("diablo_" + pkg, Boolean.TRUE.equals(p.args[0])).apply();
            }
        });

        H.hook(H.find(view, "initView"), new XC_MethodHook() {
            @Override protected void afterHookedMethod(MethodHookParam p) {
                if (!Cfg.on(Features.GAME_KEEP_RMTIME)) return;
                try {
                    Object v = p.thisObject;
                    Context c = ctx(v);
                    if (c == null || perfMode(v) != 4) return;
                    String pkg = str(v, "mCurrentPackageName");
                    boolean want = pkg != null && c.getSharedPreferences(PREFS, 0).getBoolean("diablo_" + pkg, false);
                    boolean open = de.robv.android.xposed.XposedHelpers.getBooleanField(v, "isRedmagicTimeCheckboxOpen");
                    if (!want || open) return;
                    de.robv.android.xposed.XposedHelpers.setBooleanField(v, "isRedmagicTimeCheckboxOpen", true);
                    Object cb = de.robv.android.xposed.XposedHelpers.getObjectField(v, "redmagicTimeCheckbox");
                    de.robv.android.xposed.XposedHelpers.callMethod(v, "setChecked", cb, true);
                    de.robv.android.xposed.XposedHelpers.callMethod(v, "isShowMoreVideo", true);
                    Lx.i("GameSpace: restored RedMagic Time = on for " + pkg + " (Diablo mode)");
                } catch (Throwable t) { Lx.e("GameSpace: initView restore", t); }
            }
        });
    }

    private static final String PREFS = "rmtweaks_redmagic_time";

    private static Context ctx(Object view) {
        try { Object c = de.robv.android.xposed.XposedHelpers.getObjectField(view, "mContext"); return c instanceof Context ? (Context) c : null; }
        catch (Throwable t) { return view instanceof android.view.View ? ((android.view.View) view).getContext() : null; }
    }
    private static String str(Object o, String field) {
        try { Object s = de.robv.android.xposed.XposedHelpers.getObjectField(o, field); return s == null ? null : s.toString(); } catch (Throwable t) { return null; }
    }
    private static int perfMode(Object view) {
        Context c = ctx(view);
        return c == null ? -1 : android.provider.Settings.Global.getInt(c.getContentResolver(), "performance_mode_value", 2);
    }
}
