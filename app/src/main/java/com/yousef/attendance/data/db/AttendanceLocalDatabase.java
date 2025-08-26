package com.yousef.attendance.data.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

public class AttendanceLocalDatabase extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "attendance";         // Database Name
    public static final int DATABASE_Version = 1;                    // Database Version
    private final Context context;

    //All tables names______________________________________________________________________________
    public static String teachers = "teachers";
    public static String lectures = "lectures";
    public static String students = "students";
    public static String halls = "halls";
    public static String majors = "majors";
    public static String majorCourses = "major_courses";
    public static String subjects = "subjects";
    public static String attendance = "attendance";
    public static String courses = "courses";
    public static String universities = "universities";
    public static String collages = "collages";


    //All tables creation___________________________________________________________________________
    public static String CREATE_LECTURES_TABLE = "CREATE TABLE " + lectures
            + " ( lecture_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " hall_id INTEGER ,"
            + " major_id INTEGER ,"
            + " teacher_id INTEGER ,"
            + " subject_id INTEGER ,"
            + " lecture_start_at VARCHAR(225) ,"
            + " lecture_day VARCHAR(225) ,"
            + " lecture_date VARCHAR(225) ,"
            + " lecture_type VARCHAR(225) ,"
            + " lecture_num_hours VARCHAR(225) );";

    public static String CREATE_STUDENTS_TABLE = "CREATE TABLE " + students
            + " (student_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " student_name VARCHAR(255) ,"
            + " student_sem VARCHAR(255) ,"
            + " major_id VARCHAR(225));";

    public static String CREATE_DOCTORS_TABLE = "CREATE TABLE " + teachers
            + " (doctor_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " doctor_name VARCHAR(255) ,"
            + " doctor_username VARCHAR(225) ,"
            + " doctor_password VARCHAR(225));";

    public static String CREATE_HALLS_TABLE = "CREATE TABLE " + halls
            + " (hall_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " hall_name VARCHAR(225));";

    public static String CREATE_UNIVERSITIES_TABLE = "CREATE TABLE " + universities
            + " (university_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " university_name VARCHAR(225));";

    public static String CREATE_COLLAGES_TABLE = "CREATE TABLE " + collages
            + " (collage_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " university_id INTEGER ,"
            + " collage_name VARCHAR(225));";

    public static String CREATE_SUBJECTS_TABLE = "CREATE TABLE " + subjects
            + " (subject_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " subject_name VARCHAR(225));";

    public static String CREATE_MAJORS_TABLE = "CREATE TABLE " + majors
            + " (major_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " major_name VARCHAR(255) ,"
            + " major_collage VARCHAR(225) ,"
            + " major_sem_num VARCHAR(225));";

    public static String CREATE_MAJOR_COURSES_TABLE = "CREATE TABLE " + majorCourses
            + " (major_courses_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " course_id INTEGER ,"
            + " major_id INTEGER ,"
            + " sem_num INTEGER ,"
            + " start_date VARCHAR(225));";

    public static String CREATE_ATTENDANCE_TABLE = "CREATE TABLE " + attendance
            + " (attendance_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " student_id VARCHAR(255) ,"
            + " lecture_id VARCHAR(255) ,"
            + " attendance_status VARCHAR(225));";

    public static String CREATE_COURSES_TABLE = "CREATE TABLE " + courses
            + " (course_id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + " subject_id INTEGER ,"
            + " course_lectures_num INTEGER ,"
            + " course_lectures_hours INTEGER);";

    public static final String DROP_LECTURE_TABLE = "DROP TABLE IF EXISTS " + lectures;
    public static final String DROP_DOCTOR_TABLE = "DROP TABLE IF EXISTS " + teachers;
    public static final String DROP_STUDENTS_TABLE = "DROP TABLE IF EXISTS " + students;
    public static final String DROP_HALLS_TABLE = "DROP TABLE IF EXISTS " + halls;
    public static final String DROP_SUBJECTS_TABLE = "DROP TABLE IF EXISTS " + subjects;
    public static final String DROP_MAJORS_TABLE = "DROP TABLE IF EXISTS " + majors;
    public static final String DROP_MAJOR_COURSES_TABLE = "DROP TABLE IF EXISTS " + majorCourses;
    public static final String DROP_ATTENDANCE_TABLE = "DROP TABLE IF EXISTS " + majors;
    public static final String DROP_COURSES_TABLE = "DROP TABLE IF EXISTS " + courses;
    public static final String DROP_UNIVERSITIES_TABLE = "DROP TABLE IF EXISTS " + universities;
    public static final String DROP_COLLAGES_TABLE = "DROP TABLE IF EXISTS " + collages;


    // Database constructor_________________________________________________________________________
    public AttendanceLocalDatabase(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_Version);
        this.context = context;
    }

    // Creating database tables_____________________________________________________________________
    @Override
    public void onCreate(SQLiteDatabase db) {
        try {
            db.execSQL(CREATE_DOCTORS_TABLE);
            db.execSQL(CREATE_STUDENTS_TABLE);
            db.execSQL(CREATE_LECTURES_TABLE);
            db.execSQL(CREATE_HALLS_TABLE);
            db.execSQL(CREATE_SUBJECTS_TABLE);
            db.execSQL(CREATE_MAJORS_TABLE);
            db.execSQL(CREATE_MAJOR_COURSES_TABLE);
            db.execSQL(CREATE_ATTENDANCE_TABLE);
            db.execSQL(CREATE_COURSES_TABLE);
            db.execSQL(CREATE_UNIVERSITIES_TABLE);
            db.execSQL(CREATE_COLLAGES_TABLE);
        } catch (Exception e) {
            Toast.makeText(context.getApplicationContext(), " ERROR: " + e, Toast.LENGTH_LONG).show();
        }
    }

    // Updating database ___________________________________________________________________________
    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        try {
            Toast.makeText(context.getApplicationContext(), "On Upgrade", Toast.LENGTH_LONG).show();
            db.execSQL(DROP_LECTURE_TABLE);
            db.execSQL(DROP_DOCTOR_TABLE);
            db.execSQL(DROP_STUDENTS_TABLE);
            db.execSQL(DROP_HALLS_TABLE);
            db.execSQL(DROP_SUBJECTS_TABLE);
            db.execSQL(DROP_MAJORS_TABLE);
            db.execSQL(DROP_MAJOR_COURSES_TABLE);
            db.execSQL(DROP_ATTENDANCE_TABLE);
            db.execSQL(DROP_COURSES_TABLE);
            db.execSQL(DROP_UNIVERSITIES_TABLE);
            db.execSQL(DROP_COLLAGES_TABLE);
            onCreate(db);
        } catch (Exception e) {
            Toast.makeText(context.getApplicationContext(), " ERROR: " + e, Toast.LENGTH_LONG).show();
        }
    }
}
