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

/** Runtime discovery of plugin IDs declared by the firmware's Game Assist PluginConfig. */
final class Eq {
    private Eq() {}

    private static final String SOUND = "sound_effect";
    private static final Pattern AUDIO_KEY = Pattern.compile("(^|_)(eq|equalizer|sound|audio|effect|effects|dts)(_|$)");
    private static final Pattern JSON_KEY = Pattern.compile("\"([A-Za-z0-9_]+)\"\\s*:");
    private static final Pattern ID = Pattern.compile("[a-z][a-z0-9_]{2,39}");
    private static final java.util.Set<String> NOT_IDS = new java.util.HashSet<>(java.util.Arrays.asList(
            "true", "false", "null", "none", "default", "enabled", "disabled", "plugin", "plugins",
            "success", "failure", "unknown", "visible", "hidden", "on", "off"));

    static boolean isAudioFlag(String key) {
        if (key == null) return false;
        String value = key.toLowerCase(Locale.ROOT);
        return SOUND.equals(value) || AUDIO_KEY.matcher(value).find();
    }

    /** Preserve the ROM's own entries, then append IDs from fields that look like plugin declarations. */
    static List<String> withAllPlugins(List<?> current, Class<?> config) {
        List<String> out = new ArrayList<>(current == null ? 8 : current.size() + 8);
        if (current != null) {
            for (Object item : current) {
                if (item == null) continue;
                String value = String.valueOf(item);
                if (!out.contains(value)) out.add(value);
            }
        }

        LinkedHashSet<String> ids = new LinkedHashSet<>();
        // The sound/effects plugin is hidden from the default catalogue on some firmware builds.
        ids.add(SOUND);
        if (config != null) {
            for (Field field : config.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) continue;
                String name = field.getName().toLowerCase(Locale.ROOT);
                boolean catalogueField = name.contains("plugin") || name.contains("catalog")
                        || name.contains("feature") || name.endsWith("_ids") || name.endsWith("ids");
                if (!catalogueField) continue;
                try {
                    field.setAccessible(true);
                    collect(field.get(null), ids, true);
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
            Matcher matcher = JSON_KEY.matcher(s);
            boolean foundJsonKey = false;
            while (matcher.find()) {
                foundJsonKey = true;
                add(matcher.group(1), ids);
            }
            if (allowScalar && !foundJsonKey) add(s, ids);
            return;
        }
        if (value instanceof Map) {
            for (Map.Entry<?, ?> entry : ((Map<?, ?>) value).entrySet()) {
                collect(entry.getKey(), ids, true);
                collect(entry.getValue(), ids, true);
            }
            return;
        }
        if (value instanceof Collection) {
            for (Object item : (Collection<?>) value) collect(item, ids, true);
            return;
        }
        Class<?> type = value.getClass();
        if (type.isArray()) {
            int length = Array.getLength(value);
            for (int i = 0; i < length; i++) collect(Array.get(value, i), ids, true);
        }
    }

    private static void add(String value, LinkedHashSet<String> ids) {
        if (value == null) return;
        String id = value.trim().toLowerCase(Locale.ROOT);
        if (ID.matcher(id).matches() && !NOT_IDS.contains(id)) ids.add(id);
    }
}
