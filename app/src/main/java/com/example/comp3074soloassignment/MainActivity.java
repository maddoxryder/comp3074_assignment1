package com.example.comp3074soloassignment;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    EditText etHours, etRate, etTax;
    TextView tvPay, tvOvertime, tvTotal, tvTaxResult;
    Button btnCalc, btnAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etHours = findViewById(R.id.etHours);
        etRate = findViewById(R.id.etRate);
        etTax = findViewById(R.id.etTax);
        tvPay = findViewById(R.id.tvPay);
        tvOvertime = findViewById(R.id.tvOvertimePay);
        tvTotal = findViewById(R.id.tvTotalPay);
        tvTaxResult = findViewById(R.id.tvTax);
        btnCalc = findViewById(R.id.btnCalculate);
        btnAbout = findViewById(R.id.btnAbout);

        btnCalc.setOnClickListener(v -> calculatePay());
        btnAbout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
        });
    }

    private void calculatePay() {
        try {
            double hours = Double.parseDouble(etHours.getText().toString());
            double rate = Double.parseDouble(etRate.getText().toString());
            double taxRate = Double.parseDouble(etTax.getText().toString());

            double pay, overtimePay;
            if (hours <= 40) {
                pay = hours * rate;
                overtimePay = 0;
            } else {
                pay = 40 * rate;
                overtimePay = (hours - 40) * rate * 1.5;
            }

            double totalPay = pay + overtimePay;
            double tax = pay * taxRate;

            tvPay.setText("Pay: $" + String.format("%.2f", pay));
            tvOvertime.setText("Overtime Pay: $" + String.format("%.2f", overtimePay));
            tvTotal.setText("Total Pay: $" + String.format("%.2f", totalPay));
            tvTaxResult.setText("Tax: $" + String.format("%.2f", tax));

        } catch (Exception e) {
            tvPay.setText("Please enter valid numbers.");
            tvOvertime.setText("");
            tvTotal.setText("");
            tvTaxResult.setText("");
        }
    }
}
