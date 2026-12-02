package com.hammad.redmagictweaks.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;

import java.util.Locale;

/**
 * Per-app language selection. "system" follows the device; "en" and "ru" are
 * applied only to this app and are persisted independently of Android's locale.
 */
public final class AppLanguage {
    private static final String PREFS = "app_language";
    private static final String KEY = "language";

    private AppLanguage() { }

    public static String get(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .getString(KEY, "system");
    }

    public static void set(Context context, String language) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit().putString(KEY, language == null ? "system" : language).apply();
    }

    public static int selectedIndex(Context context) {
        String value = get(context);
        if ("en".equals(value)) return 1;
        if ("ru".equals(value)) return 2;
        return 0;
    }

    public static Context wrap(Context base) {
        String tag = get(base);
        if (tag == null || tag.isEmpty() || "system".equals(tag)) return base;
        Locale locale = Locale.forLanguageTag(tag);
        Locale.setDefault(locale);
        Configuration config = new Configuration(base.getResources().getConfiguration());
        config.setLocale(locale);
        config.setLayoutDirection(locale);
        return base.createConfigurationContext(config);
    }
}
