package com.yousef.attendance.activities.splash;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.yousef.attendance.R;
import com.yousef.attendance.activities.home.MainActivity;
import com.yousef.attendance.activities.users.LoginActivity;
import com.yousef.attendance.utils.AttendancePrefs;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    LinearLayout LLDots;
    ViewPager viewPager;
    TextView txtNext, splashSkipBtn;
    AttendancePrefs attendancePrefs;
    int[] layouts;
    TextView[] dots;
    MyViewAdapter viewAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spalsh);

        getSupportActionBar().hide();
        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        attendancePrefs = new AttendancePrefs(this);
        if (!attendancePrefs.isItFirstTimeLunch()) {
            if (attendancePrefs.isLoggedIn()){
                startMain();
            }else {
                lunchLoginScreen();
            }
        }

        LLDots = findViewById(R.id.ll_dots);
        viewPager = findViewById(R.id.viewpager);
        txtNext = findViewById(R.id.txt_next);
        splashSkipBtn = findViewById(R.id.splash_skip_btn);


        layouts = new int[]{
                R.layout.intro_one,
                R.layout.intro_two,
                R.layout.intro_three
        };

        txtNext.setOnClickListener(v -> {
            int current = getItem(+1);
            if (current < layouts.length) {
                viewPager.setCurrentItem(current);
            } else {
                lunchLoginScreen();
            }
        });

        splashSkipBtn.setOnClickListener(v -> {
            viewPager.setCurrentItem(layouts.length-1);
        });

        viewAdapter = new MyViewAdapter();
        viewPager.setAdapter(viewAdapter);
        viewPager.addOnPageChangeListener(onPageChangeListener);

        addBottomDots(0);
    }

    ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() {
        @Override
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

        }

        @Override
        public void onPageSelected(int position) {
            addBottomDots(position);
            if (position == layouts.length - 1) {
                txtNext.setText("START");
            } else {
                txtNext.setText("NEXT");
            }
        }

        @Override
        public void onPageScrollStateChanged(int state) {

        }
    };

    private void startMain() {
        startActivity(new Intent(this, MainActivity.class));
        overridePendingTransition(Animation.ZORDER_BOTTOM, Animation.ZORDER_BOTTOM);
        finish();
    }

    private void addBottomDots(int current) {
        dots = new TextView[layouts.length];
        int[] activeColors = getResources().getIntArray(R.array.active);
        int[] inActiveColors = getResources().getIntArray(R.array.inactive);
        LLDots.removeAllViews();

        for (int i = 0; i < dots.length; i++) {
            dots[i] = new TextView(this);
            dots[i].setText(Html.fromHtml("&#8226"));
            dots[i].setTextSize(50);
            dots[i].setTextColor(inActiveColors[current]);
            LLDots.addView(dots[i]);
        }

        if (dots.length > 0) {
            dots[current].setTextColor(activeColors[current]);
        }
    }

    public class MyViewAdapter extends PagerAdapter {

        LayoutInflater layoutInflater;

        public MyViewAdapter() {
        }

        @Override
        public int getCount() {
            return layouts.length;
        }

        @NonNull
        @Override
        public Object instantiateItem(@NonNull ViewGroup container, int position) {

            layoutInflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View view = layoutInflater.inflate(layouts[position], container, false);
            container.addView(view);
            return view;
        }

        @Override
        public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
            return view == object;
        }

        @Override
        public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
            View v = (View) object;
            container.removeView(v);
        }
    }


    private void lunchLoginScreen() {
        attendancePrefs.setIsFirstTimeLunch(false);
        startActivity(new Intent(this, LoginActivity.class));
        overridePendingTransition(Animation.ZORDER_BOTTOM, Animation.ZORDER_BOTTOM);
        finish();
    }

    private int getItem(int i) {
        return viewPager.getCurrentItem() + 1;
    }
}