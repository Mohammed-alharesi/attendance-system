package com.yousef.attendance.activities.users;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.yousef.attendance.R;
import com.yousef.attendance.activities.home.MainActivity;
import com.yousef.attendance.utils.AttendancePrefs;
import com.yousef.attendance.data.api.Methods;
import com.yousef.attendance.data.api.RetrofitClient;
import com.yousef.attendance.models.TeacherModel;
import com.yousef.attendance.utils.LocaleManager;

import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    String username, password;
    TeacherModel.data.user t;
    TeacherModel.data d;
    AttendancePrefs prefs;

    Button login;
    EditText user, pass;
    TextView loginCannotLogin;
    ProgressBar loginProgressBar;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Objects.requireNonNull(getSupportActionBar()).hide();
/*
        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN
        );
*/
        login = findViewById(R.id.login);
        user = findViewById(R.id.login_username);
        pass = findViewById(R.id.login_password);
        loginCannotLogin = findViewById(R.id.login_cannot_login);
        loginProgressBar = findViewById(R.id.login_progress_bar);

        prefs = new AttendancePrefs(LoginActivity.this);

        login.setOnClickListener(v -> {
            if (checkFields()){
                LocaleManager.ShowDialog(this, "Preparing Data", "Couldn't Connect!", R.drawable.prepare, R.drawable.connection_field);
                loginProgressBar.setVisibility(View.VISIBLE);
                requestLogin();
            }else {
                Toast.makeText(this, "Name & Password are REQUIRED!!", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void requestLogin() {
        Methods methods = RetrofitClient.getRetrofitInstance().create(Methods.class);
        Call<TeacherModel> teacher = methods.getTeacherInfo(username, password);

        d = new TeacherModel.data();
        t = new TeacherModel.data.user();

        teacher.enqueue(new Callback<TeacherModel>() {
            @Override
            public void onResponse(Call<TeacherModel> call, @NonNull Response<TeacherModel> response) {

                Log.d("Loginoal", "_______________" + response.message());
                Log.d("Loginoal", "_______________" + response.code());
                Log.d("Loginoal", "_______________" + response.isSuccessful());
                Log.d("Loginoal", "_______________" + response.body());

                if (response.body() != null){
                    if (response.body().isStatus()){
                        Log.d("Loginoal", response.body().toString());
                        d = response.body().getData();
                        t = d.getUser();
                        Log.d("Loginoal", response.body().getData().getUser().getTeacher_name());

                        prefs.putNewVarInSharedPrefs("LoggedIn", true);
                        prefs.putNewVarInSharedPrefs("TeacherId", t.getTeacher_id());
                        prefs.putNewVarInSharedPrefs("TeacherName", t.getTeacher_name());
                        prefs.putNewVarInSharedPrefs("TeacherUsername", t.getTeacher_username());
                        prefs.putNewVarInSharedPrefs("TeacherPass", password);
                        startMain();
                        loginProgressBar.setVisibility(View.GONE);

                    }else {
                        Toast.makeText(LoginActivity.this, "Something went wrong! Try again", Toast.LENGTH_SHORT).show();
                        loginProgressBar.setVisibility(View.GONE);
                        loginCannotLogin.setTextColor(getColor(R.color.red));
                    }
                }
            }

            @Override
            public void onFailure(Call<TeacherModel> call, Throwable t) {
                Log.d("Loginoal", "_______________" + t.getMessage());
                loginProgressBar.setVisibility(View.GONE);
                loginCannotLogin.setTextColor(getColor(R.color.red));
            }
        });
    }

    private void startMain() {
        startActivity(new Intent(this, MainActivity.class));
        overridePendingTransition(Animation.ZORDER_BOTTOM, Animation.ZORDER_BOTTOM);
        finish();
    }

    //check logging in fields are correct
    public boolean checkFields(){
        username = user.getText().toString();
        password = pass.getText().toString();
        if (username.isEmpty()) {
            user.setError("Email is required!");
            user.setFocusable(true);
            return false;
        } else if (password.isEmpty()) {
            pass.setError("Password is required!");
            pass.setFocusable(true);
            return false;
        } else {
            return true;
        }
    }
}