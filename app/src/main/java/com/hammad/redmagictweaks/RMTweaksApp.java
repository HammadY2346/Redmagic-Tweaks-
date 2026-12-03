package com.hammad.redmagictweaks;
import android.app.Application;
/** Initializes the app-specific locale before any Activity inflates resources. */
public final class RMTweaksApp extends Application { @Override public void onCreate(){super.onCreate();UiPrefs.ensureApplicationLocale(this);} }
