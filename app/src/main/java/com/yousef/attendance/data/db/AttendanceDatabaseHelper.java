package com.yousef.attendance.data.db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.NonNull;

import com.yousef.attendance.models.TeacherModel;


public class AttendanceDatabaseHelper {
    AttendanceLocalDatabase attendanceLocalDataBase;
    SQLiteDatabase db;
    ContentValues contentValues;

    public AttendanceDatabaseHelper(Context context) {
        this.attendanceLocalDataBase = new AttendanceLocalDatabase(context);
    }


    //_______________________________________ All Add / Insert  Methods ____________________________

    // insert into doctors table
    public boolean addTeacher(@NonNull TeacherModel.data.user newTeacher) {
        db = attendanceLocalDataBase.getWritableDatabase();
        contentValues = new ContentValues();
        contentValues.clear();
        contentValues.put("doctor_id", newTeacher.getTeacher_id());
        contentValues.put("doctor_name", newTeacher.getTeacher_name());
        contentValues.put("doctor_username", newTeacher.getTeacher_username());

        long check = db.insert(AttendanceLocalDatabase.teachers, null, contentValues);
        return check != -1;
    }

    // insert into lectures table
//    public boolean addLecture(@NonNull MainLectureModel.data newLecture) {
//        db = attendanceLocalDataBase.getWritableDatabase();
//        contentValues = new ContentValues();
//        contentValues.clear();
//        contentValues.put("hall_id", newLecture.getHall_name());
//        contentValues.put("major_id", newLecture.getMajorID());
//        contentValues.put("teacher_id", newLecture.getTeacherID());
//        contentValues.put("subject_id", newLecture.getSubjectID());
//        contentValues.put("lecture_start_at", newLecture.getLectureStartAt());
//        contentValues.put("lecture_day", newLecture.getLectureDay());
//        contentValues.put("lecture_date", newLecture.getLectureDate());
//        contentValues.put("lecture_type", newLecture.getLectureType());
//        contentValues.put("lecture_num_hours", newLecture.getLectureNumOfHours());
//
//        long check = db.insert(AttendanceLocalDatabase.lectures, null, contentValues);
//        return check != -1;
//    }

    // insert into students table
//    public boolean addStudent(@NonNull StudentModel newStudent) {
//        db = attendanceLocalDataBase.getWritableDatabase();
//        contentValues = new ContentValues();
//        contentValues.clear();
//        contentValues.put("student_id", newStudent.getStudentID());
//        contentValues.put("student_name", newStudent.getStudentName());
//        contentValues.put("student_sem", newStudent.getStudentSem());
//        contentValues.put("major_id", newStudent.getMajorID());
//
//        long check = db.insert(AttendanceLocalDatabase.students, null, contentValues);
//        return check != -1;
//    }



    //_______________________________________ All Get / Select  Methods ____________________________

    // select from users table
    @SuppressLint("Range")
    public TeacherModel.data.user getDoctorData(String[] whereName) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] columns = {"doctor_id", "doctor_name", "doctor_username", "doctor_password"};
        @SuppressLint("Recycle") Cursor cursor = db.query(AttendanceLocalDatabase.teachers,
                columns,
                "doctor_username = ? ",
                whereName,
                null,
                null,
                null,
                "1");
        TeacherModel.data.user teacher = new TeacherModel.data.user();
        while (cursor.moveToNext()) {
            teacher.setTeacher_id(cursor.getInt(cursor.getColumnIndex("doctor_id")));
            teacher.setTeacher_username(cursor.getString(cursor.getColumnIndex("doctor_name")));
            teacher.setTeacher_username(cursor.getString(cursor.getColumnIndex("doctor_username")));
        }
        return teacher;
    }




    //_______________________________________ All Edit / Update  Methods ___________________________


    //change product quantity after sale operation
    public void updateLecture(String id, String qty) {
        db = attendanceLocalDataBase.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("product_qty", qty);
        long check = db.update("product_cart", values, "cart_id=?", new String[]{id});
    }




    //_______________________________________ All Delete / Drop  Methods ___________________________

    // delete from doctors table
    public long deleteDoctor(String name) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {name};
        return db.delete(AttendanceLocalDatabase.teachers, "doctor_name = ?", whereArgs);
    }

    // delete from lectures table
    public boolean deleteLecture(String id) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {id};
        long check = db.delete(AttendanceLocalDatabase.lectures, "lecture_id = ?", whereArgs);
        return check != -1;
    }

    // delete from students table
    public boolean deleteStudent(String id) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {id};
        long check = db.delete(AttendanceLocalDatabase.students, "student_id = ?", whereArgs);
        return check != -1;
    }

    // delete from Halls table
    public boolean deleteHall(String id) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {id};
        long check = db.delete(AttendanceLocalDatabase.halls, "hall_id = ?", whereArgs);
        return check != -1;
    }

    // delete from Majors table
    public boolean deleteMajor(String id) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {id};
        long check = db.delete(AttendanceLocalDatabase.majors, "major_id = ?", whereArgs);
        return check != -1;
    }

    // delete from MajorCourses table
    public boolean deleteMajorCourse(String id) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {id};
        long check = db.delete(AttendanceLocalDatabase.majorCourses, "major_courses_id = ?", whereArgs);
        return check != -1;
    }

    // delete from Subjects table
    public boolean deleteSubject(String id) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {id};
        long check = db.delete(AttendanceLocalDatabase.subjects, "subject_id = ?", whereArgs);
        return check != -1;
    }

    // delete from Attendance table
    public boolean deleteAttendance(String id) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {id};
        long check = db.delete(AttendanceLocalDatabase.attendance, "attendance_id = ?", whereArgs);
        return check != -1;
    }

    // delete from courses table
    public boolean deleteCourse(String id) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {id};
        long check = db.delete(AttendanceLocalDatabase.courses, "course_id = ?", whereArgs);
        return check != -1;
    }

    // delete from Universities table
    public boolean deleteUniversity(String id) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {id};
        long check = db.delete(AttendanceLocalDatabase.universities, "university_id = ?", whereArgs);
        return check != -1;
    }

    // delete from Collages table
    public boolean deleteCollage(String id) {
        db = attendanceLocalDataBase.getWritableDatabase();
        String[] whereArgs = {id};
        long check = db.delete(AttendanceLocalDatabase.collages, "collage_id = ?", whereArgs);
        return check != -1;
    }


    /*
_____________________________________ All Backup & Import  Methods ______________________89___
    public void backup(String outFileName, @NonNull Context context) {
        //database path
        final String inFileName = context.getApplicationContext().getDatabasePath(AttendanceLocalDatabase.DATABASE_NAME).toString();
        try {
            File dbFile = new File(inFileName);
            FileInputStream fis = new FileInputStream(dbFile);

            // Open the empty db as the output stream
            OutputStream output = new FileOutputStream(outFileName);

            // Transfer bytes from the input file to the output file
            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                output.write(buffer, 0, length);
            }

            // Close the streams
            output.flush();
            output.close();
            fis.close();

            Toasty.success(context, context.getString(R.string.backup_completed_successfully), Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toasty.error(context, R.string.unable_to_backup_database_retry, Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    public void importDB(String inFileName, @NonNull Context context) {
        final String outFileName = context.getApplicationContext().getDatabasePath(AttendanceLocalDatabase.DATABASE_NAME).toString();
        try {
            File dbFile = new File(inFileName);
            FileInputStream fis = new FileInputStream(dbFile);

            // Open the empty db as the output stream
            OutputStream output = new FileOutputStream(outFileName);

            // Transfer bytes from the input file to the output file
            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                output.write(buffer, 0, length);
            }

            // Close the streams
            output.flush();
            output.close();
            fis.close();

            Toasty.success(context, R.string.database_Import_completed, Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toasty.error(context, R.string.unable_to_import_database_retry, Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }
*/

}
