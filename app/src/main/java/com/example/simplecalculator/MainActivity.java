package com.example.simplecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText inputFirstNumber, inputSecondNumber;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);
    }

    public void calculate2Numbers(View view) {
        String StrNumber1 = inputFirstNumber.getText().toString().trim();
        String StrNumber2 = inputSecondNumber.getText().toString().trim();

        if (StrNumber1.isEmpty() || StrNumber2.isEmpty()) {
            Toast.makeText(this, "Invalid numbers. Please enter 2 numbers.", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            double Number1 = Double.parseDouble(StrNumber1);
            double Number2 = Double.parseDouble(StrNumber2);
            double result;

            int id = view.getId();
            if (id == R.id.buttonPlus) {
                result = Number1 + Number2;
            } else if (id == R.id.buttonMinus) {
                result = Number1 - Number2;
            } else if (id == R.id.buttonMultiply) {
                result = Number1 * Number2;
            } else {
                if (Number2 == 0) {
                    Toast.makeText(this, "Cannot divide by 0", Toast.LENGTH_LONG).show();
                    return;
                }
                result = Number1 / Number2;
            }
            DecimalFormat format = new DecimalFormat("0.###");
            String formattedResult = format.format(result);
            textResult.setTextSize(20);
            textResult.setText("Result: " + formattedResult);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid numbers. Please enter 2 numbers.", Toast.LENGTH_LONG).show();
        }
    }
}