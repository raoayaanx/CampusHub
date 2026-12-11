package com.example.campushub;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

/** Internal data source: SQLite database holding the courses. */
public class DBHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "campus.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "courses";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "title TEXT NOT NULL, instructor TEXT NOT NULL, credits INTEGER NOT NULL)");
        seed(db, "Mobile App Development", "Dr. Ayesha Khan", 3);
        seed(db, "Database Systems", "Prof. Bilal Ahmed", 3);
        seed(db, "Data Structures", "Dr. Sara Malik", 4);
        seed(db, "Operating Systems", "Prof. Usman Ali", 3);
        seed(db, "Computer Networks", "Dr. Hina Raza", 3);
        seed(db, "Software Engineering", "Prof. Omar Farooq", 2);
    }

    private void seed(SQLiteDatabase db, String title, String instructor, int credits) {
        db.insert(TABLE, null, values(title, instructor, credits));
    }

    private ContentValues values(String title, String instructor, int credits) {
        ContentValues cv = new ContentValues();
        cv.put("title", title);
        cv.put("instructor", instructor);
        cv.put("credits", credits);
        return cv;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        Cursor c = getReadableDatabase().query(TABLE, null, null, null, null, null, "id DESC");
        while (c.moveToNext()) {
            list.add(new Course(
                    c.getInt(c.getColumnIndexOrThrow("id")),
                    c.getString(c.getColumnIndexOrThrow("title")),
                    c.getString(c.getColumnIndexOrThrow("instructor")),
                    c.getInt(c.getColumnIndexOrThrow("credits"))));
        }
        c.close();
        return list;
    }

    public long insertCourse(String title, String instructor, int credits) {
        return getWritableDatabase().insert(TABLE, null, values(title, instructor, credits));
    }

    public int updateCourse(Course course) {
        return getWritableDatabase().update(TABLE,
                values(course.getTitle(), course.getInstructor(), course.getCredits()),
                "id=?", new String[]{String.valueOf(course.getId())});
    }

    public int deleteCourse(int id) {
        return getWritableDatabase().delete(TABLE, "id=?", new String[]{String.valueOf(id)});
    }
}
