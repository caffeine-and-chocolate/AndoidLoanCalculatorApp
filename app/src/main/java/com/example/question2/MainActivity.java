package com.example.question2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
//import java.util.*;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    public EditText principalAmnt, intRate, period;
    public TextView result;
    public Button btnCalcInterest, btnCalcRepayment, btnQuit;
    public Button btnNum1, btnNum2, btnNum3, btnNum4, btnNum5, btnNum6;
    public Button btnNum7, btnNum8, btnNum9, btnNum0, btnDel, btnClear;

    public EditText focusedField;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI Elements
        principalAmnt = findViewById(R.id.principalAmnt);
        intRate = findViewById(R.id.intRate);
        period = findViewById(R.id.period);
        result = findViewById(R.id.result);
        btnCalcInterest = findViewById(R.id.btnCalcInterest);
        btnCalcRepayment = findViewById(R.id.btnCalcRepayment);
        btnQuit = findViewById(R.id.btnQuit);
        btnNum1 = findViewById(R.id.btnNum1);
        btnNum2 = findViewById(R.id.btnNum2);
        btnNum3 = findViewById(R.id.btnNum3);
        btnNum4 = findViewById(R.id.btnNum4);
        btnNum5 = findViewById(R.id.btnNum5);
        btnNum6 = findViewById(R.id.btnNum6);
        btnNum7 = findViewById(R.id.btnNum7);
        btnNum8 = findViewById(R.id.btnNum8);
        btnNum9 = findViewById(R.id.btnNum9);
        btnNum0 = findViewById(R.id.btnNum0);
        btnDel = findViewById(R.id.btnDel);
        btnClear = findViewById(R.id.btnClear);


        assignId(btnNum1,R.id.btnNum1);
        assignId(btnNum2,R.id.btnNum2);
        assignId(btnNum3,R.id.btnNum3);
        assignId(btnNum4,R.id.btnNum4);
        assignId(btnNum5,R.id.btnNum5);
        assignId(btnNum6,R.id.btnNum6);
        assignId(btnNum7,R.id.btnNum7);
        assignId(btnNum8,R.id.btnNum8);
        assignId(btnNum9,R.id.btnNum9);
        assignId(btnNum0,R.id.btnNum0);


        // Button to Calculate Simple Interest
        btnCalcInterest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSimpleInterest();
            }
        });

        // Button to Calculate Loan Repayment
        btnCalcRepayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLoanRepayment();
            }
        });

        // Button to Quit the Application
        btnQuit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Close the application
            }
        });

        // Set focus listener to determine which EditText is currently focused
        principalAmnt.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) focusedField = principalAmnt;
        });

        intRate.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) focusedField = intRate;
        });

        period.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) focusedField = period;
        });

        numBtnsListeners();
    }


    void assignId(Button btn, int id){
        btn = findViewById(id);
        btn.setOnClickListener(this);
    }



    @Override
    public void onClick(View view) {

        Button button = (Button) view;
        String buttonTxt = button.getText().toString();


        if(buttonTxt.equals("CLEAR")) {

            focusedField.getText().clear();

        }

        if(buttonTxt.equals("DELETE")){
            if (focusedField != null) {
                String currentText = focusedField.getText().toString();
                if (currentText.length() > 0) {
                    focusedField.setText(currentText.substring(0, currentText.length() - 1));
                }
            }
        }if (focusedField != null && !buttonTxt.equals("CLEAR") && !buttonTxt.equals("DELETE")) {
            focusedField.append(buttonTxt);
        }

        principalAmnt.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                focusedField = principalAmnt;
            }
        });

        intRate.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                focusedField = intRate;
            }
        });

        period.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                focusedField = period;
            }
        });

    }


    // Method to calculate simple interest
    private void calculateSimpleInterest() {
        try {
            double principal = Double.parseDouble(principalAmnt.getText().toString());
            double rate = Double.parseDouble(intRate.getText().toString());
            double time = Double.parseDouble(period.getText().toString());

            double simpleInterest = (principal * rate * time) / 100;

            result.setText("Simple Interest: R" + String.format("%.2f", simpleInterest));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    // Method to calculate loan repayment
    private void calculateLoanRepayment() {
        try {
            double principal = Double.parseDouble(principalAmnt.getText().toString());
            double rate = Double.parseDouble(intRate.getText().toString());
            double time = Double.parseDouble(period.getText().toString());

            double rateNew = rate/100;
            double firstCalc = principal + (principal * rateNew * time);
            double secondCalc = time * 12;

            double totalRepayment = firstCalc / secondCalc;

            result.setText("Total Repayment: R" + String.format("%.2f", totalRepayment));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void numBtnsListeners() {
        int[] buttonIds = {
                R.id.btnNum0, R.id.btnNum1, R.id.btnNum2, R.id.btnNum3,
                R.id.btnNum4, R.id.btnNum5, R.id.btnNum6, R.id.btnNum7,
                R.id.btnNum8, R.id.btnNum9, R.id.btnDel, R.id.btnClear
        };

        for (int id : buttonIds) {
            findViewById(id).setOnClickListener(this::numBtnsClicked);
        }
    }

    private void numBtnsClicked(View view) {
        Button button = (Button) view;
        EditText focusedEditText = getCurrentFocus() instanceof EditText ? (EditText) getCurrentFocus() : null;

        if (focusedEditText != null) {
            String currentText = focusedEditText.getText().toString();
            focusedEditText.setText(currentText + button.getText().toString());
        }
    }
}