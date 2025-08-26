package com.yousef.attendance.adapters;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.yousef.attendance.activities.home.LectureActivity;
import com.yousef.attendance.R;
import com.yousef.attendance.models.MainLectureModel;
import com.yousef.attendance.utils.LocaleManager;

import java.sql.Time;
import java.sql.Timestamp;
import java.time.DayOfWeek;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Timer;

public class MainLectureAdapter extends RecyclerView.Adapter<MainLectureViewHolder> {

    private Context context;
    private List<MainLectureModel.data> lectures;

    public MainLectureAdapter(Context context, List<MainLectureModel.data> lectures) {
        this.context = context;
        this.lectures = lectures;
    }

    @NonNull
    @Override
    public MainLectureViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.main_luctre_model, parent, false);
        return new MainLectureViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MainLectureViewHolder holder1, int position) {

        final MainLectureViewHolder holder = holder1;
        MainLectureModel.data lecture = lectures.get(position);

        int lecture_id = lecture.getLecture_id();
        String subject_name = lecture.getSubject_name();
        String lecture_start_at_date = lecture.getLecture_start_at().substring(0,lecture.getLecture_start_at().indexOf(" "));
        String lecture_start_at_hour = lecture.getLecture_start_at().substring(lecture.getLecture_start_at().indexOf(" ")+1, lecture.getLecture_start_at().indexOf(" ")+6);
        String major_name = lecture.getMajor_name();
        String semester_num = String.valueOf(lecture.getSemester_num());
        String hall_name = lecture.getHall_name();
        String course_lecture_hours = String.valueOf(lecture.getCourse_lecture_hours());
        String teacher_name = lecture.getTeacher_name();
        int level = (lecture.getSemester_num()+1) / 2;
        int img = R.drawable.one;;

        switch (level) {
            case 1:
                img = R.drawable.one;
                holder.levelImg.setImageResource(img);
                holder.dateOfLecture.setBackgroundResource(R.drawable.main_model_corner_for_time_date_sky);
                holder.startTimeOfLecture.setBackgroundResource(R.drawable.main_model_corner_for_time_date_sky);
                break;
            case 2:
                img = R.drawable.two;
                holder.levelImg.setImageResource(img);
                holder.dateOfLecture.setBackgroundResource(R.drawable.main_model_corner_for_time_date_blue);
                holder.startTimeOfLecture.setBackgroundResource(R.drawable.main_model_corner_for_time_date_blue);
                break;
            case 3:
                img = R.drawable.three;
                holder.levelImg.setImageResource(img);
                holder.dateOfLecture.setBackgroundResource(R.drawable.main_model_corner_for_time_date_prpl);
                holder.startTimeOfLecture.setBackgroundResource(R.drawable.main_model_corner_for_time_date_prpl);
                break;
            case 4:
                img = R.drawable.four;
                holder.levelImg.setImageResource(img);
                holder.dateOfLecture.setBackgroundResource(R.drawable.main_model_corner_for_time_date_orng);
                holder.startTimeOfLecture.setBackgroundResource(R.drawable.main_model_corner_for_time_date_orng);
                break;
        }

        String dayOfLecture = LocaleManager.getDay(lecture_start_at_date);

        holder.majorName.setText(major_name);
        holder.dateOfLecture.setText(lecture_start_at_date);
        holder.dayOfLecture.setText(dayOfLecture.substring(0,3));
        holder.hallName.setText(hall_name);
        holder.startTimeOfLecture.setText(lecture_start_at_hour);
        holder.subjectName.setText(subject_name);
        int finalImg = img;
        holder.lectureView.setOnClickListener(v -> {
            Intent toLectureActivity = new Intent(context, LectureActivity.class);
            toLectureActivity.putExtra("lectureID", lecture_id);
            toLectureActivity.putExtra("major", major_name);
            toLectureActivity.putExtra("level", level);
            toLectureActivity.putExtra("imgOfLevel", finalImg);
            toLectureActivity.putExtra("dayOfLecture", dayOfLecture.substring(0,3));
            toLectureActivity.putExtra("subjectName", subject_name);
            toLectureActivity.putExtra("hallName", hall_name);
            toLectureActivity.putExtra("dateOfLecture", lecture_start_at_date);
            toLectureActivity.putExtra("startTimeOfLecture", lecture_start_at_hour);
            toLectureActivity.putExtra("teacherName", teacher_name);
            toLectureActivity.putExtra("semNum", semester_num);
            toLectureActivity.putExtra("lectureNumOfHours", course_lecture_hours);
            context.startActivity(toLectureActivity);
        });

    }

    @Override
    public int getItemCount() {
        return lectures.size();
    }

}

class MainLectureViewHolder extends RecyclerView.ViewHolder {

    ImageView levelImg;
    TextView majorName;
    TextView dayOfLecture;
    TextView dateOfLecture;
    TextView startTimeOfLecture;
    TextView subjectName;
    TextView hallName;
    LinearLayout lectureView;

    public MainLectureViewHolder(@NonNull View itemView) {
        super(itemView);

        levelImg = itemView.findViewById(R.id.level_img);
        majorName = itemView.findViewById(R.id.major_name);
        dayOfLecture = itemView.findViewById(R.id.day_of_lecture);
        dateOfLecture = itemView.findViewById(R.id.date_of_lecture);
        startTimeOfLecture = itemView.findViewById(R.id.start_time_of_lecture);
        subjectName = itemView.findViewById(R.id.name_of_subject);
        hallName = itemView.findViewById(R.id.hall_name);
        lectureView = itemView.findViewById(R.id.lecture_view);
    }
}