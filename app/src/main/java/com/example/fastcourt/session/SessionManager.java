package com.example.fastcourt.session;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "USER_SESSION";
    private static final String KEY_ID_USER = "id_user";
    private SharedPreferences pref;
    private SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void saveUserId(int idUser) {
        editor.putInt(KEY_ID_USER, idUser);
        editor.apply();
    }

    public int getUserId() {
        return pref.getInt(KEY_ID_USER, -1);
    }

    public void clear() {
        editor.clear();
        editor.apply();
    }
}
