package com.yousef.attendance.activities.home;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ismaeldivita.chipnavigation.ChipNavigationBar;
import com.yousef.attendance.R;
import com.yousef.attendance.activities.reports.ReportsActivity;
import com.yousef.attendance.activities.settings.SettingsActivity;
import com.yousef.attendance.utils.AttendancePrefs;
import com.yousef.attendance.activities.users.profile.ProfileActivity;
import com.yousef.attendance.adapters.MainLectureAdapter;
import com.yousef.attendance.data.api.Methods;
import com.yousef.attendance.data.api.RetrofitClient;
import com.yousef.attendance.models.MainLectureModel;
import com.yousef.attendance.utils.LocaleManager;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {


    RecyclerView todayList, tomorrowList;
    MainLectureAdapter todayLectureAdapter, tomorrowLectureAdapter;
    List<MainLectureModel.data> lectures;
    ChipNavigationBar chipNavigationBar;
    ImageButton homeSync, homeFilter;
    ProgressBar mainLoadingProgressBar1, mainLoadingProgressBar2;
    AttendancePrefs attendancePrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getSupportActionBar().hide();
        init();
        chipProcess();
        prepareLecturesList();

        homeSync.setOnClickListener(v -> LocaleManager.sync(this));
    }

    @SuppressLint("NotifyDataSetChanged")
    private void prepareLecturesList() {

        lectures.add(
                new MainLectureModel.data(
                        1,
                        "Fun",
                        "2022-06-29 02:02:00",
                        "IT",
                        7,
                        "06",
                        2,
                        "Nema"
                )

        );
        String url = "/api/getTeacherTodayLectures/" + attendancePrefs.getTeacherId();
        AttendancePrefs attendancePrefs = new AttendancePrefs(this);
        Methods methods = RetrofitClient.getRetrofitInstance().create(Methods.class);
        Call<MainLectureModel> call = methods.getTeacherLectures(url);

        call.enqueue(new Callback<MainLectureModel>() {
            @Override
            public void onResponse(Call<MainLectureModel> call, Response<MainLectureModel> response) {
                Log.d("TAG", "response.code: " + response.code());

                if (response.body() != null){
                    if (response.body().isStatus()) {
                        ArrayList<MainLectureModel.data> data = response.body().getData();

                        for (MainLectureModel.data lecture : data) {
                            lectures.add(
                                    new MainLectureModel.data(
                                            lecture.getLecture_id(),
                                            lecture.getSubject_name(),
                                            lecture.getLecture_start_at(),
                                            lecture.getMajor_name(),
                                            lecture.getSemester_num(),
                                            lecture.getHall_name(),
                                            lecture.getCourse_lecture_hours(),
                                            lecture.getTeacher_name()
                                    )

                            );
                        }
                    }
                }
                mainLoadingProgressBar1.setVisibility(View.GONE);
                mainLoadingProgressBar2.setVisibility(View.GONE);
                todayLectureAdapter.notifyDataSetChanged();
                tomorrowLectureAdapter.notifyDataSetChanged();
            }

            @Override
            public void onFailure(Call<MainLectureModel> call, Throwable t) {
                Log.d("TAG", "ERROR Receiving Data: " + t.getMessage());
            }
        });
    }

    @SuppressLint("NotifyDataSetChanged")
    private void init() {
        attendancePrefs = new AttendancePrefs(this);
        lectures = new ArrayList<>();
        todayList = findViewById(R.id.today_lecture_list);
        tomorrowList = findViewById(R.id.tomorrow_lecture_list);
        chipNavigationBar = findViewById(R.id.bottom_nav_home);
        homeSync = findViewById(R.id.home_sync);
//        homeFilter = findViewById(R.id.home_filter);
        mainLoadingProgressBar1 = findViewById(R.id.main_loading_progress_bar1);
        mainLoadingProgressBar2 = findViewById(R.id.main_loading_progress_bar2);

        todayLectureAdapter = new MainLectureAdapter(this, lectures);
        tomorrowLectureAdapter = new MainLectureAdapter(this, lectures);
        LinearLayoutManager todayLotMgr = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.HORIZONTAL, false);
        LinearLayoutManager TomorrowLotMgr = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.HORIZONTAL, false);
        todayList.setLayoutManager(todayLotMgr);
        tomorrowList.setLayoutManager(TomorrowLotMgr);
        todayList.setAdapter(todayLectureAdapter);
        tomorrowList.setAdapter(tomorrowLectureAdapter);
        todayLectureAdapter.notifyDataSetChanged();
        tomorrowLectureAdapter.notifyDataSetChanged();

        chipNavigationBar.setItemSelected(R.id.home, true);
    }

    // to get the bottom bar ready - MainActivity
    private void chipProcess() {
        chipNavigationBar.setItemSelected(R.id.home, true);
        chipNavigationBar.setOnItemSelectedListener(i -> {
            if (i == R.id.settings) {
                openSettings();
            } else if (i == R.id.reports) {
                openReports();
            } else if (i == R.id.profile) {
                openProfile();
            }
        });
    }

    // navigate to the SettingsActivity
    private void openSettings() {
        startActivity(new Intent(MainActivity.this, SettingsActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.settings, true);
        overridePendingTransition(0, 0);
    }


    // navigate to the ReportsActivity
    private void openReports() {
        startActivity(new Intent(MainActivity.this, ReportsActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.reports, true);
        overridePendingTransition(0, 0);
    }

    // navigate to the ProfileActivity
    private void openProfile() {
        startActivity(new Intent(MainActivity.this, ProfileActivity.class));
        finish();
        chipNavigationBar.setItemSelected(R.id.profile, true);
        overridePendingTransition(0, 0);
    }
}