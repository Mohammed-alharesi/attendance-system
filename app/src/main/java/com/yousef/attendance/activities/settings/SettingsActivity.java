package com.yousef.attendance.activities.settings;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.ismaeldivita.chipnavigation.ChipNavigationBar;
import com.yousef.attendance.R;
import com.yousef.attendance.activities.home.MainActivity;
import com.yousef.attendance.activities.reports.ReportsActivity;
import com.yousef.attendance.activities.users.profile.ProfileActivity;
import com.yousef.attendance.utils.LocaleManager;

public class SettingsActivity extends AppCompatActivity {

    ChipNavigationBar chipNavigationBar;
    CardView languageCard, securityCard, privacyCard,
            aboutAppCard, aboutUsCard, rateAppCard,
            shareAppCard, helpCard, logoutCard;
    TextView languageCardTxt;
    RadioButton settingsLanguageArabic, settingsLanguageEnglish;
    ImageButton settingsLanguageDown;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        getSupportActionBar().hide();
        init();
        chipProcess();

        languageCardTxt.setOnClickListener(v -> {
            if (settingsLanguageArabic.getVisibility() == View.GONE){
                settingsLanguageArabic.setVisibility(View.VISIBLE);
                settingsLanguageEnglish.setVisibility(View.VISIBLE);
                settingsLanguageDown.setImageResource(R.drawable.up_icon_for_more);
            }else {
                settingsLanguageArabic.setVisibility(View.GONE);
                settingsLanguageEnglish.setVisibility(View.GONE);
                settingsLanguageDown.setImageResource(R.drawable.drop_down_icon);
            }
        });

        settingsLanguageDown.setOnClickListener(v -> {
            if (settingsLanguageArabic.getVisibility() == View.GONE){
                settingsLanguageArabic.setVisibility(View.VISIBLE);
                settingsLanguageEnglish.setVisibility(View.VISIBLE);
                settingsLanguageDown.setImageResource(R.drawable.up_icon_for_more);
            }else {
                settingsLanguageArabic.setVisibility(View.GONE);
                settingsLanguageEnglish.setVisibility(View.GONE);
                settingsLanguageDown.setImageResource(R.drawable.drop_down_icon);
            }
        });

        if (LocaleManager.getLanguagePref(this).equals("ar")){
            settingsLanguageArabic.setChecked(true);
        }else if (LocaleManager.getLanguagePref(this).equals("en")){
            settingsLanguageEnglish.setChecked(true);
        }

        settingsLanguageArabic.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (!LocaleManager.getLanguagePref(this).equals("ar")) {
                if (isChecked) {
                    setNewLocale(SettingsActivity.this, LocaleManager.ARABIC);
                    settingsLanguageArabic.setChecked(true);
                }
            }
        });

        settingsLanguageEnglish.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (!LocaleManager.getLanguagePref(this).equals("en")) {
                if (isChecked) {
                    setNewLocale(SettingsActivity.this, LocaleManager.ENGLISH);
                    settingsLanguageEnglish.setChecked(true);
                }
            }
        });


    }

    private void setNewLocale(@NonNull AppCompatActivity mContext, @LocaleManager.LocaleDef String language) {
        LocaleManager.setNewLocale(this, language);
        Intent intent = mContext.getIntent();
        startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK));
    }

    private void init() {
        chipNavigationBar = findViewById(R.id.bottom_nav_settings);
        languageCard = findViewById(R.id.language_card);
        securityCard = findViewById(R.id.security_card);
        privacyCard = findViewById(R.id.privacy_card);
        aboutAppCard = findViewById(R.id.about_app_card);
        aboutUsCard = findViewById(R.id.about_us_card);
        rateAppCard = findViewById(R.id.rate_app_card);
        shareAppCard = findViewById(R.id.share_app_card);
        helpCard = findViewById(R.id.help_card);
        logoutCard = findViewById(R.id.logout_card);

        languageCardTxt = findViewById(R.id.language_card_txt);
        settingsLanguageArabic = findViewById(R.id.settings_language_arabic);
        settingsLanguageEnglish = findViewById(R.id.settings_language_english);
        settingsLanguageDown = findViewById(R.id.settings_language_down);

    }

    // to get the bottom bar ready - SettingsActivity
    private void chipProcess() {

        chipNavigationBar.setItemSelected(R.id.settings, true);
        chipNavigationBar.setOnItemSelectedListener(i -> {
            if (i == R.id.reports) {
                openReports();
            } else if (i == R.id.profile) {
                openProfile();
            } else if (i == R.id.home) {
                openHome();
            }
        });
    }

    // navigate to the ReportsActivity
    private void openReports() {
        startActivity(new Intent(SettingsActivity.this, ReportsActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.reports, true);
        overridePendingTransition(0, 0);
    }

    // navigate to the ProfileActivity
    private void openProfile() {
        startActivity(new Intent(SettingsActivity.this, ProfileActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.profile, true);
        overridePendingTransition(0, 0);
    }

    // navigate to the MainActivity
    private void openHome() {
        startActivity(new Intent(SettingsActivity.this, MainActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.home, true);
        overridePendingTransition(0, 0);
    }
}