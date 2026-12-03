package com.hammad.redmagictweaks.xposed;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Runtime plugin-ID discovery for the firmware's Game Assist PluginConfig catalogue. */
final class Eq {
    private Eq() {}
    static final String SOUND = "sound_effect";
    private static final Pattern KEY = Pattern.compile("(^|_)(eq|equalizer|sound|audio|effect|effects|dts)(_|$)");
    private static final Pattern JSON_KEY = Pattern.compile("\"([A-Za-z0-9_]+)\"\\s*:");
    private static final Pattern ID = Pattern.compile("[a-z][a-z0-9_]{2,39}");
    private static final java.util.Set<String> NOT_IDS = new java.util.HashSet<>(java.util.Arrays.asList(
            "true", "false", "null", "none", "default", "enabled", "disabled", "plugin", "plugins",
            "success", "failure", "unknown", "visible", "hidden", "on", "off"));

    static boolean isEq(String id) {
        if (id == null) return false;
        String s = id.toLowerCase(Locale.ROOT);
        return SOUND.equals(s) || KEY.matcher(s).find();
    }

    /**
     * Preserve the ROM's own entries, then append IDs found only in fields that look
     * like plugin/catalogue declarations. Do not scrape every static String in the
     * class: unrelated constants can look like IDs and create broken plugin tiles.
     */
    static List<String> withEq(List<?> current, Class<?> config) {
        List<String> out = new ArrayList<>(current == null ? 8 : current.size() + 8);
        if (current != null) for (Object o : current) {
            String value = String.valueOf(o);
            if (!out.contains(value)) out.add(value);
        }

        LinkedHashSet<String> ids = new LinkedHashSet<>();
        ids.add(SOUND);
        if (config != null) {
            for (Field f : config.getDeclaredFields()) {
                if (!Modifier.isStatic(f.getModifiers()) || f.isSynthetic()) continue;
                String name = f.getName().toLowerCase(Locale.ROOT);
                boolean catalogueField = name.contains("plugin") || name.contains("catalog")
                        || name.contains("feature") || name.endsWith("_ids") || name.endsWith("ids");
                if (!catalogueField) continue;
                try {
                    f.setAccessible(true);
                    collect(f.get(null), ids, true);
                } catch (Throwable ignored) { }
            }
        }

        int before = out.size();
        for (String id : ids) if (!out.contains(id)) out.add(id);
        return out.size() == before ? null : out;
    }

    private static void collect(Object value, LinkedHashSet<String> ids, boolean allowScalar) {
        if (value == null) return;
        if (value instanceof String) {
            String s = ((String) value).trim();
            Matcher m = JSON_KEY.matcher(s);
            while (m.find()) add(m.group(1), ids);
            if (allowScalar && m.reset().find() == false) add(s, ids);
            return;
        }
        if (value instanceof Map) {
            Map<?, ?> map = (Map<?, ?>) value;
            for (Map.Entry<?, ?> e : map.entrySet()) {
                collect(e.getKey(), ids, true);
                collect(e.getValue(), ids, true);
            }
            return;
        }
        if (value instanceof Collection) {
            for (Object item : (Collection<?>) value) collect(item, ids, true);
            return;
        }
        Class<?> type = value.getClass();
        if (type.isArray()) {
            int n = Array.getLength(value);
            for (int i = 0; i < n; i++) collect(Array.get(value, i), ids, true);
        }
    }

    private static void add(String value, LinkedHashSet<String> ids) {
        if (value == null) return;
        String id = value.trim().toLowerCase(Locale.ROOT);
        if (ID.matcher(id).matches() && !NOT_IDS.contains(id)) ids.add(id);
    }
}
