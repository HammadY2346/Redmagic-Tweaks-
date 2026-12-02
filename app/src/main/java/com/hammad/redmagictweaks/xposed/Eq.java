package com.hammad.redmagictweaks.xposed;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Verified Equalizer plugin ID plus audio-related IDs exposed by the firmware PluginConfig. */
final class Eq {
    private Eq() {}
    static final String SOUND = "sound_effect";
    private static final Pattern KEY = Pattern.compile("(^|_)(eq|equalizer|sound|audio|effect|effects|dts)(_|$)");
    private static final Pattern JSON_KEY = Pattern.compile("\"([A-Za-z0-9_]+)\"\\s*:");
    private static final Pattern ID = Pattern.compile("[a-z][a-z0-9_]{2,39}");

    static boolean isEq(String id) {
        if (id == null) return false;
        String s = id.toLowerCase(Locale.ROOT);
        return SOUND.equals(s) || KEY.matcher(s).find();
    }

    /** Copy the firmware list and append missing audio plugin IDs. */
    static List<String> withEq(List<?> current, Class<?> config) {
        List<String> out = new ArrayList<>(current == null ? 4 : current.size() + 4);
        if (current != null) for (Object o : current) out.add(String.valueOf(o));
        LinkedHashSet<String> ids = new LinkedHashSet<>();
        ids.add(SOUND);
        if (config != null) {
            for (Field f : config.getDeclaredFields()) {
                if (!Modifier.isStatic(f.getModifiers()) || f.getType() != String.class || f.isSynthetic()) continue;
                try {
                    f.setAccessible(true);
                    Object v = f.get(null);
                    if (!(v instanceof String)) continue;
                    String value = ((String) v).trim();
                    if (value.startsWith("{") && value.contains(":")) {
                        Matcher m = JSON_KEY.matcher(value);
                        while (m.find()) if (isEq(m.group(1))) ids.add(m.group(1));
                    } else if (isEq(f.getName()) && ID.matcher(value).matches() && isEq(value)) {
                        ids.add(value);
                    }
                } catch (Throwable ignored) { }
            }
        }
        int before = out.size();
        for (String id : ids) if (!out.contains(id)) out.add(id);
        return out.size() == before ? null : out;
    }
}
