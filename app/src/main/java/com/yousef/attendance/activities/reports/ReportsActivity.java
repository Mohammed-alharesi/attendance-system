package com.yousef.attendance.activities.reports;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ismaeldivita.chipnavigation.ChipNavigationBar;
import com.yousef.attendance.R;
import com.yousef.attendance.activities.home.MainActivity;
import com.yousef.attendance.activities.users.profile.ProfileActivity;
import com.yousef.attendance.activities.settings.SettingsActivity;
import com.yousef.attendance.adapters.SavedReportsAdapter;
import com.yousef.attendance.models.SavedReportsModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ReportsActivity extends AppCompatActivity {

    RecyclerView savedReportsList;
    SavedReportsAdapter savedReportsAdapter;
    List<SavedReportsModel> reports;
    ChipNavigationBar chipNavigationBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        Objects.requireNonNull(getSupportActionBar()).hide();
        init();
        chipProcess();
        prepareSavedReportsList();
    }

    @SuppressLint("NotifyDataSetChanged")
    private void prepareSavedReportsList() {
        reports.add(
                new SavedReportsModel(
                        2,
                        "Mon",
                        "Computer Science",
                        "Software Engineering",
                        "12/12/2022"
                )
        );

        reports.add(
                new SavedReportsModel(
                        3,
                        "Wed",
                        "English",
                        "Translation A",
                        "6/6/2022"
                )
        );

        reports.add(
                new SavedReportsModel(
                        4,
                        "Thu",
                        "Accounting",
                        "Maths",
                        "8/6/2022"
                )
        );

        reports.add(
                new SavedReportsModel(
                        1,
                        "Mon",
                        "IS",
                        "Analyzing",
                        "1/2/2022"
                )
        );

        savedReportsAdapter.notifyDataSetChanged();
    }

    @SuppressLint("NotifyDataSetChanged")
    private void init() {
        savedReportsList = findViewById(R.id.saved_reports_list);
        chipNavigationBar = findViewById(R.id.bottom_nav_reports);
        reports = new ArrayList<>();

        savedReportsAdapter = new SavedReportsAdapter(this, reports);
        LinearLayoutManager todayLotMgr = new LinearLayoutManager(getApplicationContext(),
                LinearLayoutManager.VERTICAL,
                false);
        savedReportsList.setLayoutManager(todayLotMgr);
        savedReportsList.setAdapter(savedReportsAdapter);
        savedReportsAdapter.notifyDataSetChanged();
    }

    // to get the bottom bar ready - ReportsActivity
    private void chipProcess() {
        chipNavigationBar.setItemSelected(R.id.reports, true);
        chipNavigationBar.setOnItemSelectedListener(i -> {
            if (i == R.id.settings) {
                openSettings();
            } else if (i == R.id.profile) {
                openProfile();
            } else if (i == R.id.home) {
                openHome();
            }
        });
    }

    // navigate to the SettingsActivity
    private void openSettings() {
        startActivity(new Intent(ReportsActivity.this, SettingsActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.settings, true);
        overridePendingTransition(0, 0);
    }

    // navigate to the ProfileActivity
    private void openProfile() {
        startActivity(new Intent(ReportsActivity.this, ProfileActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.profile, true);
        overridePendingTransition(0, 0);
    }

    // navigate to the MainActivity
    private void openHome() {
        startActivity(new Intent(ReportsActivity.this, MainActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.home, true);
        overridePendingTransition(0, 0);
    }
}