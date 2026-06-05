package com.example.electricitybillapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {


    TextView textDetail;

    Spinner spinnerMonth;

    EditText editUnit;
    EditText editRebate;

    Button btnEdit;
    Button btnUpdate;
    Button btnCancel;
    Button btnDelete;

    LinearLayout editLayout;

    DBHelper dbHelper;

    int id;
    String month;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        textDetail = findViewById(R.id.textDetail);

        spinnerMonth = findViewById(R.id.spinnerMonth);

        editUnit = findViewById(R.id.editUnit);
        editRebate = findViewById(R.id.editRebate);

        btnEdit = findViewById(R.id.btnEdit);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnCancel = findViewById(R.id.btnCancel);
        btnDelete = findViewById(R.id.btnDelete);

        editLayout = findViewById(R.id.editLayout);

        dbHelper = new DBHelper(this);

        editLayout.setVisibility(View.GONE);

        String[] months = {
                "January",
                "February",
                "March",
                "April",
                "May",
                "June",
                "July",
                "August",
                "September",
                "October",
                "November",
                "December"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        months
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerMonth.setAdapter(adapter);

        id = getIntent().getIntExtra("id", 0);

        month = getIntent().getStringExtra("month");

        int unit = getIntent().getIntExtra("unit", 0);

        int rebate = getIntent().getIntExtra("rebate", 0);

        double total = getIntent().getDoubleExtra("total", 0);

        double finalCost = getIntent().getDoubleExtra("final", 0);

        for (int i = 0; i < months.length; i++) {

            if (months[i].equals(month)) {

                spinnerMonth.setSelection(i);
                break;
            }
        }

        showDetail(
                unit,
                rebate,
                total,
                finalCost
        );

        btnEdit.setOnClickListener(v -> {

            editLayout.setVisibility(View.VISIBLE);

            btnEdit.setVisibility(View.GONE);
            btnDelete.setVisibility(View.GONE);

            editUnit.setText(
                    String.valueOf(unit)
            );

            editRebate.setText(
                    String.valueOf(rebate)
            );

        });

        btnCancel.setOnClickListener(v -> {

            editLayout.setVisibility(View.GONE);

            btnEdit.setVisibility(View.VISIBLE);
            btnDelete.setVisibility(View.VISIBLE);

        });

        btnUpdate.setOnClickListener(v -> {

            String updatedMonth =
                    spinnerMonth.getSelectedItem().toString();

            int updatedUnit =
                    Integer.parseInt(
                            editUnit.getText().toString()
                    );

            int updatedRebate =
                    Integer.parseInt(
                            editRebate.getText().toString()
                    );

            double totalCharges = 0;

            if(updatedUnit <= 200){

                totalCharges =
                        updatedUnit * 0.218;

            }

            else if(updatedUnit <= 300){

                totalCharges =
                        (200 * 0.218)
                                +
                                ((updatedUnit - 200) * 0.334);

            }

            else if(updatedUnit <= 600){

                totalCharges =
                        (200 * 0.218)
                                +
                                (100 * 0.334)
                                +
                                ((updatedUnit - 300) * 0.516);

            }

            else{

                totalCharges =
                        (200 * 0.218)
                                +
                                (100 * 0.334)
                                +
                                (300 * 0.516)
                                +
                                ((updatedUnit - 600) * 0.546);

            }

            double updatedFinalCost =
                    totalCharges -
                            (totalCharges * updatedRebate / 100);

            dbHelper.updateData(
                    id,
                    updatedMonth,
                    updatedUnit,
                    updatedRebate,
                    totalCharges,
                    updatedFinalCost
            );

            month = updatedMonth;

            showDetail(
                    updatedUnit,
                    updatedRebate,
                    totalCharges,
                    updatedFinalCost
            );

            editLayout.setVisibility(View.GONE);

            btnEdit.setVisibility(View.VISIBLE);
            btnDelete.setVisibility(View.VISIBLE);

            Toast.makeText(
                    DetailActivity.this,
                    "Updated Successfully",
                    Toast.LENGTH_SHORT
            ).show();

        });

        btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(
                    DetailActivity.this
            )

                    .setTitle("Delete Record")

                    .setMessage(
                            "Are you sure you want to delete this record?"
                    )

                    .setPositiveButton("Yes",
                            (dialog, which) -> {

                                dbHelper.deleteData(id);

                                Toast.makeText(
                                        DetailActivity.this,
                                        "Deleted Successfully",
                                        Toast.LENGTH_SHORT
                                ).show();

                                finish();

                            })

                    .setNegativeButton(
                            "Cancel",
                            null
                    )

                    .show();

        });

    }

    private void showDetail(
            int unit,
            int rebate,
            double total,
            double finalCost
    ){

        String detail =
                "Month: " + month
                        + "\n\nUnit Used: " + unit
                        + "\n\nRebate: " + rebate + "%"
                        + "\n\nTotal Charges: RM "
                        + String.format("%.2f", total)
                        + "\n\nFinal Cost: RM "
                        + String.format("%.2f", finalCost);

        textDetail.setText(detail);

    }

}