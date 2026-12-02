package com.example.myapplication;

import android.content.Intent;

public class Student {

    static final String EXTRA_FIRST_NAME = "firstName";
    static final String EXTRA_LAST_NAME = "lastName";
    static final String EXTRA_EMAIL = "email";
    static final String EXTRA_CLASS = "studentClass";
    static final String EXTRA_MAJOR = "major";
    static final String EXTRA_NOTIFICATIONS = "notifications";
    static final String EXTRA_TERMS = "terms";

    String firstName;
    String lastName;
    String email;
    String studentClass;
    String major;
    boolean notifications;
    boolean terms;

    public Student(String firstName, String lastName,
                   String email, String studentClass,
                   String major, boolean notifications,
                   boolean terms) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.studentClass = studentClass;
        this.major = major;
        this.notifications = notifications;
        this.terms = terms;
    }

    // מכניס את כל פרטי התלמיד ל-Intent
    void putInto(Intent intent) {
        intent.putExtra(EXTRA_FIRST_NAME, firstName);
        intent.putExtra(EXTRA_LAST_NAME, lastName);
        intent.putExtra(EXTRA_EMAIL, email);
        intent.putExtra(EXTRA_CLASS, studentClass);
        intent.putExtra(EXTRA_MAJOR, major);
        intent.putExtra(EXTRA_NOTIFICATIONS, notifications);
        intent.putExtra(EXTRA_TERMS, terms);
    }

    // קורא תלמיד מ-Intent. אם חסר מידע מחזיר null
    static Student fromIntent(Intent intent) {
        if (intent == null) {
            return null;
        }

        String first = intent.getStringExtra(EXTRA_FIRST_NAME);
        String last = intent.getStringExtra(EXTRA_LAST_NAME);
        String mail = intent.getStringExtra(EXTRA_EMAIL);
        String cls = intent.getStringExtra(EXTRA_CLASS);
        String maj = intent.getStringExtra(EXTRA_MAJOR);

        if (first == null || last == null || mail == null
                || cls == null || maj == null) {
            return null;
        }

        return new Student(
                first, last, mail, cls, maj,
                intent.getBooleanExtra(EXTRA_NOTIFICATIONS, false),
                intent.getBooleanExtra(EXTRA_TERMS, false));
    }
}
