package com.college.androidpracticallab;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class StudentDb extends SQLiteOpenHelper {
    private static final String TABLE_NAME = "students";

    public StudentDb(Context context) {
        super(context, "students.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE students ("
                + "roll TEXT PRIMARY KEY, "
                + "name TEXT NOT NULL, "
                + "course TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    public boolean insert(String roll, String name, String course) {
        ContentValues values = new ContentValues();
        values.put("roll", roll);
        values.put("name", name);
        values.put("course", course);
        return getWritableDatabase().insert(TABLE_NAME, null, values) != -1;
    }

    public boolean update(String roll, String name, String course) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("course", course);
        return getWritableDatabase().update(
                TABLE_NAME, values, "roll=?", new String[]{roll}) > 0;
    }

    public boolean delete(String roll) {
        return getWritableDatabase().delete(
                TABLE_NAME, "roll=?", new String[]{roll}) > 0;
    }

    public String getAll() {
        StringBuilder students = new StringBuilder();
        try (Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT roll, name, course FROM students ORDER BY roll", null)) {
            while (cursor.moveToNext()) {
                students.append("Roll: ").append(cursor.getString(0))
                        .append("\nName: ").append(cursor.getString(1))
                        .append("\nCourse: ").append(cursor.getString(2))
                        .append("\n\n");
            }
        }
        return students.length() == 0 ? "No student records found." : students.toString();
    }
}
