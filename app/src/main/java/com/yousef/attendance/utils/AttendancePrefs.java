package com.yousef.attendance.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class AttendancePrefs {

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    Context context;
    int PREF_MODE = 0;
    private static final String PREF_NAME = "Attendance";
    private static final String IS_FIRST_TIME_LUNCH = "FirstTime";

    public AttendancePrefs(Context context) {
        this.context = context;
        preferences = context.getSharedPreferences(PREF_NAME, PREF_MODE);
        editor = preferences.edit();
    }


    public void setIsFirstTimeLunch(boolean firstTimeLunch){
        editor.putBoolean(IS_FIRST_TIME_LUNCH, firstTimeLunch);
        editor.commit();
    }

    public boolean isItFirstTimeLunch(){
        return preferences.getBoolean(IS_FIRST_TIME_LUNCH, true);
    }

    public void putNewVarInSharedPrefs(String varName, String varValue){
        editor.putString(varName, varValue);
        editor.commit();
    }

    public boolean isLoggedIn(){
        return preferences.getBoolean("LoggedIn", false);
    }

    public void putNewVarInSharedPrefs(String varName, int varValue){
        editor.putInt(varName, varValue);
        editor.commit();
    }

    public void putNewVarInSharedPrefs(String varName, boolean varValue){
        editor.putBoolean(varName, varValue);
        editor.commit();
    }

    public void putNewVarInSharedPrefs(String varName, float varValue){
        editor.putFloat(varName, varValue);
        editor.commit();
    }

    public String getTeacherId(String varName) {
        return preferences.getString(varName, "not found");
    }

    public int getTeacherId() {
        return preferences.getInt("TeacherId", 1);
    }
}
