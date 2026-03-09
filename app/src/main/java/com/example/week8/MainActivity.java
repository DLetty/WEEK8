package com.example.week8;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText inputFirstNumber;
    EditText inputSecondNumber;
    TextView textResult;

    Button buttonPlus;
    Button buttonMinus;
    Button buttonMultiply;
    Button buttonDivide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);

        buttonPlus = findViewById(R.id.buttonPlus);
        buttonMinus = findViewById(R.id.buttonMinus);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonDivide = findViewById(R.id.buttonDivide);

        buttonPlus.setOnClickListener(v -> calculate("+"));
        buttonMinus.setOnClickListener(v -> calculate("-"));
        buttonMultiply.setOnClickListener(v -> calculate("*"));
        buttonDivide.setOnClickListener(v -> calculate("/"));
    }

    private void calculate(String operator) {
        String first = inputFirstNumber.getText().toString();
        String second = inputSecondNumber.getText().toString();

        if (first.isEmpty() || second.isEmpty()) {
            textResult.setText("Result: Please enter both numbers");
            return;
        }

        int num1 = Integer.parseInt(first);
        int num2 = Integer.parseInt(second);

        int result = 0;

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    textResult.setText("Result: Cannot divide by zero");
                    return;
                }
                result = num1 / num2;
                break;
        }

        textResult.setText("Result: " + result);
    }
}