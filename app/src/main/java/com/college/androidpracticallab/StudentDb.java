package com.college.androidpracticallab;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/** Small local SQLite database for Practical 11. */
public class StudentDb extends SQLiteOpenHelper {
    private static final String DB_NAME = "students.db";
    private static final int VERSION = 1;
    private static final String TABLE = "students";

    public StudentDb(Context context) { super(context, DB_NAME, null, VERSION); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE +
            " (roll TEXT PRIMARY KEY, name TEXT NOT NULL, course TEXT NOT NULL)");
    }
    @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }
    public boolean insert(String roll,String name,String course) {
        ContentValues values=new ContentValues();
        values.put("roll",roll); values.put("name",name); values.put("course",course);
        return getWritableDatabase().insert(TABLE,null,values)!=-1;
    }
    public boolean delete(String roll) {
        return getWritableDatabase().delete(TABLE,"roll=?",new String[]{roll})>0;
    }
    public String getAll() {
        StringBuilder out=new StringBuilder("Saved students:\n");
        try(Cursor c=getReadableDatabase().rawQuery(
            "SELECT roll,name,course FROM "+TABLE+" ORDER BY roll",null)) {
            if(!c.moveToFirst()) return "No students saved yet.";
            do {
                out.append("\nRoll: ").append(c.getString(0))
                   .append("\nName: ").append(c.getString(1))
                   .append("\nCourse: ").append(c.getString(2)).append("\n");
            } while(c.moveToNext());
        }
        return out.toString();
    }
}
