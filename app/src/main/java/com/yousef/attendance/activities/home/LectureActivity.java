package com.yousef.attendance.activities.home;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.yousef.attendance.R;
import com.yousef.attendance.adapters.LectureScreenNamesAdapter;
import com.yousef.attendance.data.api.Methods;
import com.yousef.attendance.data.api.RetrofitClient;
import com.yousef.attendance.models.StudentModel;
import com.yousef.attendance.utils.LocaleManager;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LectureActivity extends AppCompatActivity {

    int level, imgOfLevel, lectureID;
    String major, dayOfLecture, subjectName, hallName, dateOfLecture, startTimeOfLecture,
            teacherName, semNum, lectureNumOfHours;
    List<StudentModel.data> names;
    StudentModel.data.student studentModel;
    StudentModel.data.lecture lectureModel;
    boolean areAllPresent;

    Intent fromMainActivity;
    ImageView lectureScreenLvlImg, lectureScreenMoreCardDoctorImg;
    RelativeLayout lectureScreenLvlImgBg, lectureScreenTopBar;
    ImageButton backBtn;
    TextView lectureScreenDayTxt, lectureScreenHourTxt, lectureScreenMajorName,
            lectureScreenSubjectName, lectureScreenMoreInfo, lectureScreenAllPresentTxt,
            lectureScreenNamesHeadTxt, lectureScreenSaveBtn;
    CheckBox lectureScreenAllPresentBox;
    RecyclerView lectureScreenStudentsNames;
    LectureScreenNamesAdapter lectureScreenNamesAdapter;
    CardView lectureScreenMoreCard;
    TextView lectureScreenMoreCardDoctorName, lectureScreenMoreCardTypeOfSubject, lectureScreenMoreCardHallName,
            lectureScreenMoreCardDate, lectureScreenMoreCardNumberOfHours, lectureScreenMoreCardTermName;
    CountDownTimer c = null;


    @SuppressLint("NotifyDataSetChanged")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lecture);

        getSupportActionBar().hide();
        prepareNamesList();
        initialize();


        lectureScreenAllPresentBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            areAllPresent = isChecked;
            prepareNamesList();
            lectureScreenNamesAdapter.notifyDataSetChanged();
            initialize();
        });

        if (level == 1) {
            setColorForAll(R.drawable.one, R.color.lvlOne);
        } else if (level == 2) {
            setColorForAll(R.drawable.two, R.color.lvlTwo);
        } else if (level == 3) {
            setColorForAll(R.drawable.three, R.color.lvlThree);
        } else if (level == 4) {
            setColorForAll(R.drawable.four, R.color.lvlFour);
        }

        lectureScreenDayTxt.setText(dayOfLecture);
        lectureScreenHourTxt.setText(startTimeOfLecture);
        lectureScreenMajorName.setText(major);
        lectureScreenSubjectName.setText(subjectName);

        lectureScreenMoreCardDoctorName.setText(teacherName);
        lectureScreenMoreCardTypeOfSubject.setText("Normal");
        lectureScreenMoreCardHallName.setText(hallName);
        lectureScreenMoreCardNumberOfHours.setText(lectureNumOfHours + " Hours");
        lectureScreenMoreCardTermName.setText("SEM: " + semNum);
        lectureScreenMoreCardDate.setText(dateOfLecture);

        lectureScreenSaveBtn.setOnClickListener(v -> {
            LocaleManager.sync(this);
        });

        lectureScreenMoreInfo.setOnClickListener(v -> {
            if (lectureScreenMoreCard.getVisibility() == View.VISIBLE) {
                lectureScreenMoreCard.setVisibility(View.GONE);
            } else {
                lectureScreenMoreCard.setVisibility(View.VISIBLE);
            }
        });
        backBtn.setOnClickListener(v -> {
            openHome();
        });

    }

    @SuppressLint("NotifyDataSetChanged")
    private void prepareNamesList() {
        names = new ArrayList<>();
        names.add(
                new StudentModel.data(
                        1,
                        1,
                        1,
                        0,
                        new StudentModel.data.student(1, "Ebrahim Althibani7", 1, "7"),
                        lectureModel
                )
        );
        String url = "/api/getLectucerStudents/68" ;
        Log.d("student", "_____________________"+lectureID);

        Methods methods = RetrofitClient.getRetrofitInstance().create(Methods.class);
        Call<StudentModel> call = methods.getLectureStudents(url);

        call.enqueue(new Callback<StudentModel>() {
            @Override
            public void onResponse(@NonNull Call<StudentModel> call, @NonNull Response<StudentModel> response) {
                Log.d("LectureActivityLog", "response.code: " + response.code());
                Log.d("LectureActivityLog", "response.code: " + response.body());

                if (response.body() != null){
                    if (response.body().isStatus()) {
                        ArrayList<StudentModel.data> data = response.body().getData();
                        studentModel = new StudentModel.data.student();
                        lectureModel = new StudentModel.data.lecture();

                        for (StudentModel.data student : data) {
                            studentModel = student.getStudent();
                            lectureModel = student.getLecture();
                            Log.d("LectureActivityLog", "response.code: " + student.getStudent().getStudent_name());

                            names.add(
                                    new StudentModel.data(
                                            student.getAttendance_id(),
                                            student.getLecture_id(),
                                            student.getStudent_id(),
                                            student.getAttendance_status(),
                                            studentModel,
                                            lectureModel
                                    )

                            );
                        }
                    }
                }
//                mainLoadingProgressBar1.setVisibility(View.GONE);
                lectureScreenNamesAdapter.notifyDataSetChanged();
            }

            @Override
            public void onFailure(Call<StudentModel> call, Throwable t) {
                Log.d("LectureActivityLog", "ERROR Receiving Data: " + t.getMessage());
            }
        });

    }

    @SuppressLint("NotifyDataSetChanged")
    private void initialize() {
        fromMainActivity = getIntent();
        lectureID = fromMainActivity.getIntExtra("lectureID", 1);
        major = fromMainActivity.getStringExtra("major");
        level = fromMainActivity.getIntExtra("level", 1);
        imgOfLevel = fromMainActivity.getIntExtra("imgOfLevel", 1);
        dayOfLecture = fromMainActivity.getStringExtra("dayOfLecture");
        subjectName = fromMainActivity.getStringExtra("subjectName");
        hallName = fromMainActivity.getStringExtra("hallName");
        dateOfLecture = fromMainActivity.getStringExtra("dateOfLecture");
        startTimeOfLecture = fromMainActivity.getStringExtra("startTimeOfLecture");
        teacherName = fromMainActivity.getStringExtra("teacherName");
        semNum = fromMainActivity.getStringExtra("semNum");
        lectureNumOfHours = fromMainActivity.getStringExtra("lectureNumOfHours");


        lectureScreenLvlImg = findViewById(R.id.lecture_screen_lvl_img);
        lectureScreenLvlImgBg = findViewById(R.id.lecture_screen_lvl_img_bg);
        lectureScreenTopBar = findViewById(R.id.lecture_screen_top_bar);
        backBtn = findViewById(R.id.back_btn);
        lectureScreenDayTxt = findViewById(R.id.lecture_screen_day_txt);
        lectureScreenHourTxt = findViewById(R.id.lecture_screen_hour_txt);
        lectureScreenMajorName = findViewById(R.id.lecture_screen_major_name);
        lectureScreenSubjectName = findViewById(R.id.lecture_screen_subject_name);
        lectureScreenMoreInfo = findViewById(R.id.lecture_screen_more_info);
        lectureScreenAllPresentTxt = findViewById(R.id.lecture_screen_all_present_txt);
        lectureScreenNamesHeadTxt = findViewById(R.id.lecture_screen_names_head_txt);
        lectureScreenAllPresentBox = findViewById(R.id.lecture_screen_all_present_box);
        lectureScreenStudentsNames = findViewById(R.id.lecture_screen_students_names);
        lectureScreenSaveBtn = findViewById(R.id.lecture_screen_save_btn);

        // more card
        lectureScreenMoreCard = findViewById(R.id.lecture_screen_more_card);
        lectureScreenMoreCardDoctorImg = findViewById(R.id.lecture_screen_doctor_img);
        lectureScreenMoreCardDoctorName = findViewById(R.id.lecture_screen_doctor_name);
        lectureScreenMoreCardTypeOfSubject = findViewById(R.id.lecture_screen_subject_type);
        lectureScreenMoreCardHallName = findViewById(R.id.lecture_screen_hall_name);
        lectureScreenMoreCardNumberOfHours = findViewById(R.id.lecture_screen_number_of_hours);
        lectureScreenMoreCardTermName = findViewById(R.id.lecture_screen_term_name);
        lectureScreenMoreCardDate = findViewById(R.id.lecture_screen_lecture_date);


        areAllPresent = lectureScreenAllPresentBox.isChecked();
        lectureScreenNamesAdapter = new LectureScreenNamesAdapter(this, names);
        LinearLayoutManager lectureScreenNamesMgr = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
        lectureScreenStudentsNames.setLayoutManager(lectureScreenNamesMgr);
        lectureScreenStudentsNames.setAdapter(lectureScreenNamesAdapter);
        lectureScreenNamesAdapter.notifyDataSetChanged();

    }

    @SuppressLint("UseCompatTextViewDrawableApis")
    private void setColorForAll(int img, int color) {
        lectureScreenLvlImgBg.setBackgroundColor(getResources().getColor(color, null));
        lectureScreenTopBar.setBackgroundColor(getResources().getColor(color, null));
        backBtn.setBackgroundColor(getResources().getColor(color, null));
        lectureScreenNamesHeadTxt.setBackgroundColor(getResources().getColor(color, null));
        lectureScreenSaveBtn.setBackgroundColor(getResources().getColor(color, null));
        lectureScreenLvlImg.setImageResource(img);
        lectureScreenMoreCardDoctorImg.setImageResource(R.drawable.profile_pic);
        lectureScreenMajorName.setTextColor(getResources().getColor(color, null));
        lectureScreenSubjectName.setTextColor(getResources().getColor(color, null));
        lectureScreenMoreInfo.setTextColor(getResources().getColor(color, null));
        lectureScreenAllPresentTxt.setTextColor(getResources().getColor(color, null));
        lectureScreenMoreInfo.setCompoundDrawableTintList(ColorStateList.valueOf(getResources().getColor(color, null)));
        lectureScreenMoreCardDoctorName.setTextColor(getResources().getColor(color, null));

    }

    private void openHome() {
        startActivity(new Intent(LectureActivity.this, MainActivity.class));
        finish();
    }
}