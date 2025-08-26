package com.yousef.attendance.utils;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.StringDef;

import com.yousef.attendance.R;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class LocaleManager {

    static public final String ARABIC = "ar";
    static public final String ENGLISH = "en";

    /**
     * SharedPreferences Key
     */
    private static final String LANGUAGE_KEY = "language_key";

    /**
     * set current pref locale
     */
    public static Context setLocale(Context mContext) {
        return updateResources(mContext, getLanguagePref(mContext));
    }

    /**
     * Set new Locale with context
     */
    public static Context setNewLocale(Context mContext, @LocaleDef String language) {
        setLanguagePref(mContext, language);
        return updateResources(mContext, language);
    }

    /**
     * Get saved Locale from SharedPreferences
     *
     * @param mContext current context
     * @return current locale key by default return english locale
     */
    public static String getLanguagePref(Context mContext) {
        SharedPreferences mPreferences = PreferenceManager.getDefaultSharedPreferences(mContext);
        return mPreferences.getString(LANGUAGE_KEY, ENGLISH);
    }

    /**
     * set pref key
     */
    private static void setLanguagePref(Context mContext, String localeKey) {
        SharedPreferences mPreferences = PreferenceManager.getDefaultSharedPreferences(mContext);
        mPreferences.edit().putString(LANGUAGE_KEY, localeKey).apply();
    }

    /**
     * update resource
     */
    public static Context updateResources(Context context, String language) {
        Locale locale = new Locale(language);
        Locale.setDefault(locale);
        Resources res = context.getResources();
        Configuration config = new Configuration(res.getConfiguration());
        config.setLocale(locale);
        context = context.createConfigurationContext(config);

        return context;
    }

    /**
     * get current locale
     */
    public static Locale getLocale(Resources res) {
        Configuration config = res.getConfiguration();
        return Build.VERSION.SDK_INT >= 24 ? config.getLocales().get(0) : config.locale;
    }


    @SuppressLint("SimpleDateFormat")
    public static String getDay(@NonNull String stringDate) {
        SimpleDateFormat inFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = inFormat.parse(stringDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        SimpleDateFormat outFormat = new SimpleDateFormat("EEEE");
        assert date != null;
        String day = outFormat.format(date);
        System.out.println("________day: "+ day);
        return day;
    }

    @Retention(RetentionPolicy.SOURCE)
    @StringDef({ARABIC, ENGLISH,})
    public @interface LocaleDef {
        String[] SUPPORTED_LOCALES = {ARABIC, ENGLISH};
    }

    // to sync data with server
    public static void sync(Context context) {
        Dialog syncDialog;
        syncDialog = new Dialog(context);
        syncDialog.setContentView(R.layout.sync_dialog);
        TextView syncTxt = syncDialog.findViewById(R.id.sync_txt);
        ImageView imgDone = syncDialog.findViewById(R.id.sync_done);
        syncDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        syncDialog.show();
        syncDialog.setCancelable(false);
        syncTxt.setText("Checking Internet Connection...");
        new Handler().postDelayed(() -> {
            syncTxt.setText("Synchronizing...");
            if (isNetworkConnected(context)) {
                new Handler().postDelayed(() -> {
                    syncDialog.findViewById(R.id.sync_progress).setVisibility(View.GONE);
                    syncTxt.setVisibility(View.GONE);
                    imgDone.setVisibility(View.VISIBLE);
                    syncDialog.findViewById(R.id.sync_done_txt).setVisibility(View.VISIBLE);
                    syncDialog.setCancelable(true);
                }, 4000);
            } else {
                syncDialog.findViewById(R.id.sync_progress).setVisibility(View.GONE);
                syncTxt.setText("Connection Field!");
                imgDone.setImageResource(R.drawable.connection_field);
                syncDialog.findViewById(R.id.sync_done).setVisibility(View.VISIBLE);
                syncDialog.setCancelable(false);
                new Handler().postDelayed(() -> {
                    syncTxt.setText("Saved Locally");
                    imgDone.setImageResource(R.drawable.locally_save);
                    syncDialog.setCancelable(true);
                }, 2000);
            }
        }, 1500);
    }

    public static void ShowDialog(Context context, String successTxt, String failTxt, int successDrawable, int failDrawable) {
        Dialog syncDialog;
        syncDialog = new Dialog(context);
        syncDialog.setContentView(R.layout.sync_dialog);
        TextView syncTxt = syncDialog.findViewById(R.id.sync_txt);
        ImageView imgDone = syncDialog.findViewById(R.id.sync_done);
        syncDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        syncDialog.show();
        syncDialog.setCancelable(false);
        syncTxt.setText("Checking Internet Connection...");
        new Handler().postDelayed(() -> {
            if (isNetworkConnected(context)) {
                syncTxt.setText(successTxt);
                imgDone.setImageResource(successDrawable);
            } else {
                syncTxt.setText(failTxt);
                imgDone.setImageResource(failDrawable);
            }
            imgDone.setVisibility(View.VISIBLE);
            syncDialog.findViewById(R.id.sync_progress).setVisibility(View.GONE);
            syncDialog.setCancelable(true);
        }, 1500);
    }

    // to check internet Connection
    public static boolean isNetworkConnected(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

        return cm.getActiveNetworkInfo() != null && cm.getActiveNetworkInfo().isConnected();
    }

}