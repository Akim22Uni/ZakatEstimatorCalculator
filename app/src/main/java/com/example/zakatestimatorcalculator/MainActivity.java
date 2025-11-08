package com.example.zakatestimatorcalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.*;
import android.net.Uri;

public class MainActivity extends AppCompatActivity {

    EditText edtWeight, edtGoldValue;
    Spinner spnType;
    TextView txtTotalValue, txtZakatPayable, txtTotalZakat;
    Button btnCalculate, btnClear, btnAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set title
        setTitle("Zakat Estimator Calculator");

        // Link UI components
        edtWeight = findViewById(R.id.edtWeight);
        edtGoldValue = findViewById(R.id.edtGoldValue);
        spnType = findViewById(R.id.spnType);
        txtTotalValue = findViewById(R.id.txtTotalValue);
        txtZakatPayable = findViewById(R.id.txtZakatPayable);
        txtTotalZakat = findViewById(R.id.txtTotalZakat);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnClear = findViewById(R.id.btnClear);
        btnAbout = findViewById(R.id.btnAbout);

        // Spinner options
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.gold_types, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnType.setAdapter(adapter);

        // Calculate Button Click
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateZakat();
            }
        });

        // Clear Button
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edtWeight.setText("");
                edtGoldValue.setText("");
                txtTotalValue.setText("");
                txtZakatPayable.setText("");
                txtTotalZakat.setText("");
                spnType.setSelection(0);
            }
        });

        // About Button
        btnAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent aboutIntent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(aboutIntent);
            }
        });
    }

    // Calculation Logic
    private void calculateZakat() {
        try {
            double weight = Double.parseDouble(edtWeight.getText().toString());
            double goldValue = Double.parseDouble(edtGoldValue.getText().toString());
            String type = spnType.getSelectedItem().toString();

            double uruf = type.equalsIgnoreCase("Keep") ? 85 : 200;
            double totalValue = weight * goldValue;
            double payableWeight = weight - uruf;
            if (payableWeight < 0) payableWeight = 0;

            double zakatPayableValue = payableWeight * goldValue;
            double totalZakat = zakatPayableValue * 0.025;

            txtTotalValue.setText(String.format("RM %.2f", totalValue));
            txtZakatPayable.setText(String.format("RM %.2f", zakatPayableValue));
            txtTotalZakat.setText(String.format("RM %.2f", totalZakat));

        } catch (Exception e) {
            Toast.makeText(this, "Please enter valid numbers for weight and value!", Toast.LENGTH_SHORT).show();
        }
    }

    // Menu for share option
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            String appUrl = "https://github.com/aqmalhakim/ZakatEstimatorCalculator";
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Check out my Zakat Estimator Calculator App!");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Download the app from: " + appUrl);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
