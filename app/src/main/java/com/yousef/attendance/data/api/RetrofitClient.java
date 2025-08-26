package com.yousef.attendance.data.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    private static Retrofit retrofit;
//    private static final String BASE_URL = "http://192.168.43.85:8000";
    private static final String BASE_URL = "http://192.168.43.116:8000";
//    private static final String BASE_URL = "https://d05d1973-ad67-46d6-a964-199778d8d19b.mock.pstmn.io";
//     D.Nema lectures: attendance/api/getTeacherTodayLectures/1
    // D.Aljawda lectures: attendance/api/getTeacherTodayLectures/2

    public static Retrofit getRetrofitInstance(){

        if (retrofit == null){
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}
