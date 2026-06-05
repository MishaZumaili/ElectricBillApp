package com.example.electricitybillapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerMonth;
    EditText editUnit;
    SeekBar seekRebate;

    TextView textRebate;
    TextView textTotal;
    TextView textFinal;

    Button btnCalculate;
    Button btnSave;
    Button btnHistory;
    Button btnAbout;

    double totalCharges = 0;
    double finalCost = 0;

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // database
        dbHelper = new DBHelper(this);

        // connect xml
        spinnerMonth = findViewById(R.id.spinnerMonth);
        editUnit = findViewById(R.id.editUnit);
        seekRebate = findViewById(R.id.seekRebate);

        textRebate = findViewById(R.id.textRebate);
        textTotal = findViewById(R.id.textTotal);
        textFinal = findViewById(R.id.textFinal);

        btnCalculate = findViewById(R.id.btnCalculate);
        btnSave = findViewById(R.id.btnSave);
        btnHistory = findViewById(R.id.btnHistory);
        btnAbout = findViewById(R.id.btnAbout);

        // spinner month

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

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                months
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerMonth.setAdapter(adapter);

        // seekbar rebate

        seekRebate.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser
                    ) {

                        textRebate.setText(
                                "Rebate: " + progress + "%"
                        );

                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );

        // calculate button

        btnCalculate.setOnClickListener(v -> {

            String unitText =
                    editUnit.getText().toString();

            if(unitText.isEmpty()){

                editUnit.setError(
                        "Please enter electricity unit"
                );

                return;
            }

            int unit =
                    Integer.parseInt(unitText);

            if(unit < 1 || unit > 1000){

                Toast.makeText(
                        MainActivity.this,
                        "Unit must be between 1 - 1000",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int rebate =
                    seekRebate.getProgress();

            // calculate total charges

            if(unit <= 200){

                totalCharges =
                        unit * 0.218;

            }

            else if(unit <= 300){

                totalCharges =
                        (200 * 0.218)
                                +
                                ((unit - 200) * 0.334);

            }

            else if(unit <= 600){

                totalCharges =
                        (200 * 0.218)
                                +
                                (100 * 0.334)
                                +
                                ((unit - 300) * 0.516);

            }

            else{

                totalCharges =
                        (200 * 0.218)
                                +
                                (100 * 0.334)
                                +
                                (300 * 0.516)
                                +
                                ((unit - 600) * 0.546);

            }

            // calculate final cost

            finalCost =
                    totalCharges -
                            (totalCharges * rebate / 100);

            // display output

            textTotal.setText(
                    "Total Charges: RM "
                            + String.format("%.2f", totalCharges)
            );

            textFinal.setText(
                    "Final Cost: RM "
                            + String.format("%.2f", finalCost)
            );

        });

        // save button

        btnSave.setOnClickListener(v -> {

            String month =
                    spinnerMonth.getSelectedItem().toString();

            String unitText =
                    editUnit.getText().toString();

            if(unitText.isEmpty()){

                Toast.makeText(
                        MainActivity.this,
                        "Please calculate first",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int unit =
                    Integer.parseInt(unitText);

            int rebate =
                    seekRebate.getProgress();

            boolean success =
                    dbHelper.insertData(
                            month,
                            unit,
                            rebate,
                            totalCharges,
                            finalCost
                    );

            if(success){

                Toast.makeText(
                        MainActivity.this,
                        "Data Saved Successfully",
                        Toast.LENGTH_SHORT
                ).show();

                // clear form

                editUnit.setText("");

                seekRebate.setProgress(0);

                textRebate.setText("Rebate: 0%");

                textTotal.setText("Total Charges: RM 0.00");

                textFinal.setText("Final Cost: RM 0.00");

            }

            else{

                Toast.makeText(
                        MainActivity.this,
                        "Failed to Save",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

        // history button

        btnHistory.setOnClickListener(view -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    HistoryActivity.class
            );

            startActivity(intent);

        });

        // about button

        btnAbout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AboutActivity.class
            );

            startActivity(intent);

        });

    }
}