package com.yousef.attendance.models;


public class TeacherModel {

    boolean status;
    int code;
    String message;
    TeacherModel.data data;

    @Override
    public String toString() {
        return "TeacherModel{" +
                "status=" + status +
                ", code=" + code +
                ", message='" + message + '\'' +
                ", data=" + data.toString() +
                '}';
    }

    public static class data{

        TeacherModel.data.user user;

        @Override
        public String toString() {
            return "data{" +
                    "user=" + user.toString() +
                    '}';
        }

        public static class user{
            int teacher_id;
            String teacher_name;
            String teacher_username;

            @Override
            public String toString() {
                return "user{" +
                        "id=" + teacher_id +
                        ", name='" + teacher_name + '\'' +
                        ", username='" + teacher_username + '\'' +
                        '}';
            }

            public int getTeacher_id() {
                return teacher_id;
            }

            public void setTeacher_id(int teacher_id) {
                this.teacher_id = teacher_id;
            }

            public String getTeacher_name() {
                return teacher_name;
            }

            public void setTeacher_name(String teacher_name) {
                this.teacher_name = teacher_name;
            }

            public String getTeacher_username() {
                return teacher_username;
            }

            public void setTeacher_username(String teacher_username) {
                this.teacher_username = teacher_username;
            }
        }

        public TeacherModel.data.user getUser() {
            return user;
        }

        public void setUser(TeacherModel.data.user user) {
            this.user = user;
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

    public TeacherModel.data getData() {
        return data;
    }

    public void setData(TeacherModel.data data) {
        this.data = data;
    }
}
