package com.example.rbtapp.generalpref;

import android.content.Context;
import android.content.SharedPreferences;

public class GeneralSharedPreferences {

        private static final String PREF_NAME = "asbuild";
        private static GeneralSharedPreferences instance;
        private SharedPreferences sharedPreferences;
        private SharedPreferences.Editor editor;

        private GeneralSharedPreferences(Context context) {
            sharedPreferences = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            editor = sharedPreferences.edit();
        }

        public static synchronized GeneralSharedPreferences getInstance(Context context) {
            if (instance == null) {
                instance = new GeneralSharedPreferences(context);
            }
            return instance;
        }

        // Save data
        public void saveString(String key, String value) {
            editor.putString(key, value);
            editor.apply();
        }

        public void saveBoolean(String key, boolean value) {
            editor.putBoolean(key, value);
            editor.apply();
        }

        // Get data
        public String getString(String key) {
            return sharedPreferences.getString(key, null);
        }

        public boolean getBoolean(String key) {
            return sharedPreferences.getBoolean(key, false);
        }

        // Clear all
        public void clear() {
            editor.clear();
            editor.apply();
        }

}
