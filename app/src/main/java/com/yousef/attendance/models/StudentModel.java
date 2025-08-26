package com.yousef.attendance.models;

import java.util.ArrayList;

public class StudentModel {
    boolean status;
    int code;
    String message;
    ArrayList<StudentModel.data> data;

    public StudentModel(boolean status, int code, String message, ArrayList<StudentModel.data> data) {
        this.status = status;
        this.code = code;
        this.message = message;
        this.data = data;
    }



    public static class data{
        int attendance_id;
        int lecture_id;
        int student_id;
        int attendance_status;
        StudentModel.data.student student;
        StudentModel.data.lecture lecture;

        public data(int attendance_id, int lecture_id, int student_id, int attendance_status, StudentModel.data.student student, StudentModel.data.lecture lecture) {
            this.attendance_id = attendance_id;
            this.lecture_id = lecture_id;
            this.student_id = student_id;
            this.attendance_status = attendance_status;
            this.student = student;
            this.lecture = lecture;
        }

        public static class student{
            int student_id;
            String student_name;
            int major_id;
            String student_semester;

            public student(int student_id, String student_name, int major_id, String student_semester) {
                this.student_id = student_id;
                this.student_name = student_name;
                this.major_id = major_id;
                this.student_semester = student_semester;
            }

            public student() {
            }

            public int getStudent_id() {
                return student_id;
            }

            public void setStudent_id(int student_id) {
                this.student_id = student_id;
            }

            public String getStudent_name() {
                return student_name;
            }

            public void setStudent_name(String student_name) {
                this.student_name = student_name;
            }

            public int getMajor_id() {
                return major_id;
            }

            public void setMajor_id(int major_id) {
                this.major_id = major_id;
            }

            public String getStudent_semester() {
                return student_semester;
            }

            public void setStudent_semester(String student_semester) {
                this.student_semester = student_semester;
            }
        }

        public static class lecture{
            int lecture_id;
            int hall_id;
            int major_course_id;
            int teacher_id;
            String lecture_start_at;
            String created_At;
            String updated_at;

            public lecture(int lecture_id, int hall_id, int major_course_id, int teacher_id, String lecture_start_at, String created_At, String updated_at) {
                this.lecture_id = lecture_id;
                this.hall_id = hall_id;
                this.major_course_id = major_course_id;
                this.teacher_id = teacher_id;
                this.lecture_start_at = lecture_start_at;
                this.created_At = created_At;
                this.updated_at = updated_at;
            }

            public lecture() {
            }

            public int getLecture_id() {
                return lecture_id;
            }

            public void setLecture_id(int lecture_id) {
                this.lecture_id = lecture_id;
            }

            public int getHall_id() {
                return hall_id;
            }

            public void setHall_id(int hall_id) {
                this.hall_id = hall_id;
            }

            public int getMajor_course_id() {
                return major_course_id;
            }

            public void setMajor_course_id(int major_course_id) {
                this.major_course_id = major_course_id;
            }

            public int getTeacher_id() {
                return teacher_id;
            }

            public void setTeacher_id(int teacher_id) {
                this.teacher_id = teacher_id;
            }

            public String getLecture_start_at() {
                return lecture_start_at;
            }

            public void setLecture_start_at(String lecture_start_at) {
                this.lecture_start_at = lecture_start_at;
            }

            public String getCreated_At() {
                return created_At;
            }

            public void setCreated_At(String created_At) {
                this.created_At = created_At;
            }

            public String getUpdated_at() {
                return updated_at;
            }

            public void setUpdated_at(String updated_at) {
                this.updated_at = updated_at;
            }
        }

        public int getAttendance_id() {
            return attendance_id;
        }

        public void setAttendance_id(int attendance_id) {
            this.attendance_id = attendance_id;
        }

        public int getLecture_id() {
            return lecture_id;
        }

        public void setLecture_id(int lecture_id) {
            this.lecture_id = lecture_id;
        }

        public int getStudent_id() {
            return student_id;
        }

        public void setStudent_id(int student_id) {
            this.student_id = student_id;
        }

        public int getAttendance_status() {
            return attendance_status;
        }

        public void setAttendance_status(int attendance_status) {
            this.attendance_status = attendance_status;
        }

        public StudentModel.data.student getStudent() {
            return student;
        }

        public void setStudent(StudentModel.data.student student) {
            this.student = student;
        }

        public StudentModel.data.lecture getLecture() {
            return lecture;
        }

        public void setLecture(StudentModel.data.lecture lecture) {
            this.lecture = lecture;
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

    public ArrayList<StudentModel.data> getData() {
        return data;
    }

    public void setData(ArrayList<StudentModel.data> data) {
        this.data = data;
    }
}
