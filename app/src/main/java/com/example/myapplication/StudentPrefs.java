package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;

public class StudentPrefs {

    private static final String FILE_NAME = "StudentData";

    static void save(Context context, Student student) {
        SharedPreferences.Editor editor = context
                .getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
                .edit();

        editor.putString("firstName", student.firstName);
        editor.putString("lastName", student.lastName);
        editor.putString("email", student.email);
        editor.putString("studentClass", student.studentClass);
        editor.putString("major", student.major);
        editor.putBoolean("notifications", student.notifications);
        editor.putBoolean("terms", student.terms);
        editor.putBoolean("hasData", true);

        editor.apply();
    }

    // מחזיר null אם אין נתונים שמורים
    static Student load(Context context) {
        SharedPreferences preferences = context
                .getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE);

        if (!preferences.getBoolean("hasData", false)) {
            return null;
        }

        return new Student(
                preferences.getString("firstName", ""),
                preferences.getString("lastName", ""),
                preferences.getString("email", ""),
                preferences.getString("studentClass", ""),
                preferences.getString("major", ""),
                preferences.getBoolean("notifications", false),
                preferences.getBoolean("terms", false));
    }
}
