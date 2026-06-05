package com.example.electricitybillapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "ElectricityBill.db";
    public static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE bill(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "month TEXT," +
                        "unitUsed INTEGER," +
                        "rebate INTEGER," +
                        "totalCharges REAL," +
                        "finalCost REAL)"
        );

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS bill");
        onCreate(db);

    }

    // INSERT
    public boolean insertData(
            String month,
            int unitUsed,
            int rebate,
            double totalCharges,
            double finalCost
    ){

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("month", month);
        values.put("unitUsed", unitUsed);
        values.put("rebate", rebate);
        values.put("totalCharges", totalCharges);
        values.put("finalCost", finalCost);

        long result = db.insert("bill", null, values);

        return result != -1;

    }

    // VIEW ALL
    public Cursor getAllData(){

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM bill",
                null
        );

    }

    // DELETE
    public void deleteData(int id){

        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(
                "bill",
                "id=?",
                new String[]{String.valueOf(id)}
        );

    }

    // UPDATE
    public void updateData(
            int id,
            String month,
            int unitUsed,
            int rebate,
            double totalCharges,
            double finalCost
    ){

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("month", month);
        values.put("unitUsed", unitUsed);
        values.put("rebate", rebate);
        values.put("totalCharges", totalCharges);
        values.put("finalCost", finalCost);

        db.update(
                "bill",
                values,
                "id=?",
                new String[]{String.valueOf(id)}
        );

    }

}