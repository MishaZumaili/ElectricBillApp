package com.example.electricitybillapp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    ListView listViewBill;

    ArrayList<Bill> billList;

    DBHelper dbHelper;

    BillAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        listViewBill = findViewById(R.id.listViewBill);

        billList = new ArrayList<>();

        dbHelper = new DBHelper(this);

        loadData();

    }

    @Override
    protected void onResume() {
        super.onResume();

        billList.clear();

        loadData();
    }

    private void loadData(){

        Cursor cursor =
                dbHelper.getAllData();

        if(cursor.moveToFirst()){

            do{

                Bill bill = new Bill(

                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getInt(2),
                        cursor.getInt(3),
                        cursor.getDouble(4),
                        cursor.getDouble(5)

                );

                billList.add(bill);

            }

            while(cursor.moveToNext());

        }

        adapter = new BillAdapter(
                this,
                billList
        );

        listViewBill.setAdapter(adapter);

        // click item

        listViewBill.setOnItemClickListener((parent, view, position, id) -> {

            Bill selectedBill =
                    billList.get(position);

            Intent intent = new Intent(
                    HistoryActivity.this,
                    DetailActivity.class
            );

            intent.putExtra(
                    "id",
                    selectedBill.getId()
            );

            intent.putExtra(
                    "month",
                    selectedBill.getMonth()
            );

            intent.putExtra(
                    "unit",
                    selectedBill.getUnitUsed()
            );

            intent.putExtra(
                    "rebate",
                    selectedBill.getRebate()
            );

            intent.putExtra(
                    "total",
                    selectedBill.getTotalCharges()
            );

            intent.putExtra(
                    "final",
                    selectedBill.getFinalCost()
            );

            startActivity(intent);

        });

    }

}