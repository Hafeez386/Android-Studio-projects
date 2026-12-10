package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private TextView tvInput, tvResult;
    private String inputExpression = "";
    private String currentNumber = "";
    private double firstValue = Double.NaN;
    private char currentOperator = ' ';
    private boolean isResultShown = false;

    private static final char ADD = '+';
    private static final char SUBTRACT = '−';
    private static final char MULTIPLY = '×';
    private static final char DIVIDE = '÷';

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvInput = findViewById(R.id.tvInput);
        tvResult = findViewById(R.id.tvResult);

        setNumberButtonListeners();
        setOperatorButtonListeners();
    }

    private void setNumberButtonListeners() {
        int[] numberButtonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
                R.id.btnDecimal
        };

        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button button = (Button) v;
                String buttonText = button.getText().toString();

                if (isResultShown) {
                    inputExpression = "";
                    currentNumber = "";
                    isResultShown = false;
                }

                if (buttonText.equals(".")) {
                    if (currentNumber.contains(".")) {
                        return;
                    }
                    if (currentNumber.isEmpty()) {
                        currentNumber = "0.";
                    } else {
                        currentNumber += ".";
                    }
                } else {
                    if (currentNumber.equals("0")) {
                        currentNumber = buttonText;
                    } else {
                        currentNumber += buttonText;
                    }
                }

                inputExpression += buttonText;
                tvInput.setText(inputExpression);

                tryComputeIntermediate();
            }
        };

        for (int id : numberButtonIds) {
            findViewById(id).setOnClickListener(listener);
        }
    }

    private void setOperatorButtonListeners() {
        findViewById(R.id.btnPlus).setOnClickListener(v -> onOperatorClick(ADD));
        findViewById(R.id.btnSubtract).setOnClickListener(v -> onOperatorClick(SUBTRACT));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> onOperatorClick(MULTIPLY));
        findViewById(R.id.btnDivide).setOnClickListener(v -> onOperatorClick(DIVIDE));

        findViewById(R.id.btnClear).setOnClickListener(v -> {
            inputExpression = "";
            currentNumber = "";
            firstValue = Double.NaN;
            currentOperator = ' ';
            isResultShown = false;
            tvInput.setText("");
            tvResult.setText("0");
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> {
            if (isResultShown) {
                return;
            }
            if (!inputExpression.isEmpty()) {
                inputExpression = inputExpression.substring(0, inputExpression.length() - 1);
                tvInput.setText(inputExpression);
                if (!currentNumber.isEmpty()) {
                    currentNumber = currentNumber.substring(0, currentNumber.length() - 1);
                }
            }
        });

        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            if (!currentNumber.isEmpty()) {
                double val = Double.parseDouble(currentNumber) / 100.0;
                currentNumber = String.valueOf(val);
                int lastOpIndex = Math.max(
                        Math.max(inputExpression.lastIndexOf('+'), inputExpression.lastIndexOf('−')),
                        Math.max(inputExpression.lastIndexOf('×'), inputExpression.lastIndexOf('÷'))
                );
                if (lastOpIndex != -1) {
                    inputExpression = inputExpression.substring(0, lastOpIndex + 1) + currentNumber;
                } else {
                    inputExpression = currentNumber;
                }
                tvInput.setText(inputExpression);
                tvResult.setText(formatResult(val));
            }
        });

        findViewById(R.id.btnEquals).setOnClickListener(v -> {
            computeCalculation();
            if (!Double.isNaN(firstValue)) {
                tvResult.setText(formatResult(firstValue));
                inputExpression = formatResult(firstValue);
                currentNumber = formatResult(firstValue);
                isResultShown = true;
                firstValue = Double.NaN;
                currentOperator = ' ';
            }
        });
    }

    private void onOperatorClick(char op) {
        if (isResultShown) {
            isResultShown = false;
        }

        if (!currentNumber.isEmpty()) {
            double val = Double.parseDouble(currentNumber);
            if (Double.isNaN(firstValue)) {
                firstValue = val;
            } else if (currentOperator != ' ') {
                firstValue = calculate(firstValue, val, currentOperator);
                tvResult.setText(formatResult(firstValue));
            }
            currentNumber = "";
        } else if (Double.isNaN(firstValue) && !inputExpression.isEmpty()) {
            try {
                firstValue = Double.parseDouble(tvResult.getText().toString());
            } catch (Exception e) {
                firstValue = 0.0;
            }
        }

        currentOperator = op;
        if (!inputExpression.isEmpty()) {
            char lastChar = inputExpression.charAt(inputExpression.length() - 1);
            if (lastChar == '+' || lastChar == '−' || lastChar == '×' || lastChar == '÷') {
                inputExpression = inputExpression.substring(0, inputExpression.length() - 1);
            }
        }
        inputExpression += " " + op + " ";
        tvInput.setText(inputExpression);
    }

    private void tryComputeIntermediate() {
        if (!currentNumber.isEmpty() && !Double.isNaN(firstValue) && currentOperator != ' ') {
            try {
                double val = Double.parseDouble(currentNumber);
                double tempResult = calculate(firstValue, val, currentOperator);
                tvResult.setText(formatResult(tempResult));
            } catch (Exception ignored) {
            }
        } else if (!currentNumber.isEmpty()) {
            tvResult.setText(currentNumber);
        }
    }

    private void computeCalculation() {
        if (!currentNumber.isEmpty() && !Double.isNaN(firstValue) && currentOperator != ' ') {
            double val = Double.parseDouble(currentNumber);
            firstValue = calculate(firstValue, val, currentOperator);
            currentNumber = "";
        }
    }

    private double calculate(double a, double b, char op) {
        switch (op) {
            case ADD:
                return a + b;
            case SUBTRACT:
                return a - b;
            case MULTIPLY:
                return a * b;
            case DIVIDE:
                if (b == 0.0) {
                    return Double.NaN;
                }
                return a / b;
            default:
                return b;
        }
    }

    private String formatResult(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return "Error";
        }
        if (value == (long) value) {
            return String.valueOf((long) value);
        } else {
            DecimalFormat df = new DecimalFormat("#.########");
            return df.format(value);
        }
    }
}
