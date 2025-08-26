package com.yousef.attendance.data.api;

import com.yousef.attendance.models.MainLectureModel;
import com.yousef.attendance.models.StudentModel;
import com.yousef.attendance.models.TeacherModel;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Url;

public interface Methods {

//    @GET("/api/getTeacherTodayLectures/?teacher_id={teacher_id}")
//    Call<MainLectureModel> getTeacherLectures(@Path("teacher_id") int teacher_id);

    @GET()
    Call<MainLectureModel> getTeacherLectures(@Url String url);

//    @GET("/api/getLectucerStudents/?lecture_id={lecture_id}")
//    Call<StudentModel> getLectureStudents(@Path("lecture_id") int lecture_id);

    @GET()
    Call<StudentModel> getLectureStudents(@Url String url);

    @FormUrlEncoded
    @POST("/api/login")
    Call<TeacherModel> getTeacherInfo(@Field("username") String username, @Field("password") String password);
}
