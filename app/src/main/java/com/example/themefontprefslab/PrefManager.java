package com.example.themefontprefslab;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefManager {

    private static final String PREF_NAME = "ThemeFontPrefs";
    private static final String KEY_THEME = "theme";
    private static final String KEY_FONT = "fontSize";

    SharedPreferences sp;
    SharedPreferences.Editor editor;

    public PrefManager(Context context) {
        sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sp.edit();
    }

    public void saveSettings(String theme, int fontSize) {
        editor.putString(KEY_THEME, theme);
        editor.putInt(KEY_FONT, fontSize);
        editor.commit();
    }

    public String getTheme() {
        return sp.getString(KEY_THEME, "light");
    }

    public int getFontSize() {
        return sp.getInt(KEY_FONT, 16);
    }
}
