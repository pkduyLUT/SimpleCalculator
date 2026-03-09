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

    // declare the 2 second input box
    private EditText inputFirstNumber, inputSecondNumber;

    // declare the result box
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

        // find the ID of the first, second number and the result
        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);
    }

    public void calculate2Numbers(View view) {
        // Convert 2 input to string and remove all the backspace
        String StrNumber1 = inputFirstNumber.getText().toString().trim();
        String StrNumber2 = inputSecondNumber.getText().toString().trim();

        // Check if user do not enter anything
        if (StrNumber1.isEmpty() || StrNumber2.isEmpty()) {
            Toast.makeText(this, "Invalid numbers. Please enter 2 numbers.", Toast.LENGTH_LONG).show();
            return;
        }

        // try-except to catch if the user enter something like a text not number
        try {
            // convert 2 number into double type
            double Number1 = Double.parseDouble(StrNumber1);
            double Number2 = Double.parseDouble(StrNumber2);
            double result;

            // get the id of the button pressed by the user after entering 2 numbers
            int id = view.getId();
            if (id == R.id.buttonPlus) {
                result = Number1 + Number2;
            } else if (id == R.id.buttonMinus) {
                result = Number1 - Number2;
            } else if (id == R.id.buttonMultiply) {
                result = Number1 * Number2;
            } else {
                if (Number2 == 0) { // when dividing, need to check if user enter number 0
                    Toast.makeText(this, "Cannot divide by 0", Toast.LENGTH_LONG).show();
                    return;
                }
                result = Number1 / Number2;
            }

            // convert to a format that remove all redundant zero.
            DecimalFormat format = new DecimalFormat("0.###");
            String formattedResult = format.format(result);
            textResult.setTextSize(20);
            textResult.setText("Result: " + formattedResult);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid numbers. Please enter 2 numbers.", Toast.LENGTH_LONG).show();
        }
    }
}