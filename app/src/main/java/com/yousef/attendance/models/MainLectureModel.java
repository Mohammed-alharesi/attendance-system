package com.yousef.attendance.models;

import java.util.ArrayList;

public class MainLectureModel {

    boolean status;
    int code;
    String message;
    ArrayList<MainLectureModel.data> data;

    public MainLectureModel(boolean status, int code, String message, ArrayList<MainLectureModel.data> data) {
        this.status = status;
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static class data{
        int lecture_id;
        String subject_name;
        String lecture_start_at;
        String major_name;
        int semester_num;
        String hall_name;
        int course_lecture_hours;
        String teacher_name;

        public data(int lecture_id, String subject_name, String lecture_start_at, String major_name, int semester_num, String hall_name, int course_lecture_hours, String teacher_name) {
            this.lecture_id = lecture_id;
            this.subject_name = subject_name;
            this.lecture_start_at = lecture_start_at;
            this.major_name = major_name;
            this.semester_num = semester_num;
            this.hall_name = hall_name;
            this.course_lecture_hours = course_lecture_hours;
            this.teacher_name = teacher_name;
        }

        public int getLecture_id() {
            return lecture_id;
        }

        public void setLecture_id(int lecture_id) {
            this.lecture_id = lecture_id;
        }

        public String getSubject_name() {
            return subject_name;
        }

        public void setSubject_name(String subject_name) {
            this.subject_name = subject_name;
        }

        public String getLecture_start_at() {
            return lecture_start_at;
        }

        public void setLecture_start_at(String lecture_start_at) {
            this.lecture_start_at = lecture_start_at;
        }

        public String getMajor_name() {
            return major_name;
        }

        public void setMajor_name(String major_name) {
            this.major_name = major_name;
        }

        public int getSemester_num() {
            return semester_num;
        }

        public void setSemester_num(int semester_num) {
            this.semester_num = semester_num;
        }

        public String getHall_name() {
            return hall_name;
        }

        public void setHall_name(String hall_name) {
            this.hall_name = hall_name;
        }

        public int getCourse_lecture_hours() {
            return course_lecture_hours;
        }

        public void setCourse_lecture_hours(int course_lecture_hours) {
            this.course_lecture_hours = course_lecture_hours;
        }

        public String getTeacher_name() {
            return teacher_name;
        }

        public void setTeacher_name(String teacher_name) {
            this.teacher_name = teacher_name;
        }
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ArrayList<MainLectureModel.data> getData() {
        return data;
    }

    public void setData(ArrayList<MainLectureModel.data> data) {
        this.data = data;
    }
}
