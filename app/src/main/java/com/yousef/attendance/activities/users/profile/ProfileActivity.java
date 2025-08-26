package com.yousef.attendance.activities.users.profile;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.animation.Animation;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.ismaeldivita.chipnavigation.ChipNavigationBar;
import com.yousef.attendance.R;
import com.yousef.attendance.activities.home.MainActivity;
import com.yousef.attendance.activities.reports.ReportsActivity;
import com.yousef.attendance.activities.settings.SettingsActivity;
import com.yousef.attendance.utils.AttendancePrefs;
import com.yousef.attendance.activities.users.LoginActivity;

public class ProfileActivity extends AppCompatActivity {

    ChipNavigationBar chipNavigationBar;
    TextView teacherName, teacherUsername;
    ImageButton logoutBtn;

    AttendancePrefs attendancePrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        getSupportActionBar().hide();
        init();
        chipProcess();

        logoutBtn.setOnClickListener(v -> {
            attendancePrefs.putNewVarInSharedPrefs("LoggedIn", false);
            startLogin();
        });
    }

    private void startLogin() {
        startActivity(new Intent(this, LoginActivity.class));
        overridePendingTransition(Animation.ZORDER_BOTTOM, Animation.ZORDER_BOTTOM);
        finish();
    }

    private void init() {
        chipNavigationBar = findViewById(R.id.bottom_nav_profile);
        teacherName = findViewById(R.id.profile_name);
        teacherUsername = findViewById(R.id.profile_username);
        logoutBtn = findViewById(R.id.logout_btn);


        attendancePrefs = new AttendancePrefs(this);


        //set data
        Log.d("Profilerr", "_____________________" + attendancePrefs.getTeacherId("TeacherName"));
        teacherName.setText(attendancePrefs.getTeacherId("TeacherName"));
        teacherUsername.setText(attendancePrefs.getTeacherId("TeacherUsername"));
    }

    // to get the bottom bar ready - ProfileActivity
    private void chipProcess() {
        chipNavigationBar.setItemSelected(R.id.profile, true);
        chipNavigationBar.setOnItemSelectedListener(i -> {
            if (i == R.id.settings) {
                openSettings();
            } else if (i == R.id.reports) {
                openReports();
            } else if (i == R.id.home) {
                openHome();
            }
        });
    }

    // navigate to the SettingsActivity
    private void openSettings() {
        startActivity(new Intent(ProfileActivity.this, SettingsActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.settings, true);
        overridePendingTransition(0, 0);
    }

    // navigate to the ReportsActivity
    private void openReports() {
        startActivity(new Intent(ProfileActivity.this, ReportsActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.reports, true);
        overridePendingTransition(0, 0);
    }

    // navigate to the MainActivity
    private void openHome() {
        startActivity(new Intent(ProfileActivity.this, MainActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.home, true);
        overridePendingTransition(0, 0);
    }
}