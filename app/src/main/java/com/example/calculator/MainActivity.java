package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private static final char ADDITION = '+';
    private static final char SUBTRACTION = '-';
    private static final char MULTIPLICATION = '*';
    private static final char DIVISION = '/';
    private static final char PERCENT = '%';

    private char currentSymbol;
    private double firstValue = Double.NaN;
    private double secondValue;

    private TextView inputDisplay,outputDisplay;
    private DecimalFormat decimalFormat;

    private MaterialButton button0, button1, button2, button3, button4, button5, button6, button7, button8, button9;
    private MaterialButton buttonDot, buttonAdd, buttonMultiply, buttonDivide, buttonPercent;
    private MaterialButton buttonClear, buttonEqual, buttonOFF, buttonSub;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        decimalFormat = new DecimalFormat("#.###########");

        inputDisplay = findViewById(R.id.input);
        outputDisplay = findViewById(R.id.output);

        button0 = findViewById(R.id.btn0);
        button1 = findViewById(R.id.btn1);
        button2 = findViewById(R.id.btn2);
        button3 = findViewById(R.id.btn3);
        button4 = findViewById(R.id.btn4);
        button5 = findViewById(R.id.btn5);
        button6 = findViewById(R.id.btn6);
        button7 = findViewById(R.id.btn7);
        button8 = findViewById(R.id.btn8);
        button9 = findViewById(R.id.btn9);

        buttonAdd = findViewById(R.id.add);
        buttonClear = findViewById(R.id.clear);
        buttonDivide = findViewById(R.id.division);
        buttonEqual = findViewById(R.id.equal);
        buttonPercent = findViewById(R.id.percent);
        buttonSub = findViewById(R.id.subtract);
        buttonDot = findViewById(R.id.btnPoint);
        buttonMultiply = findViewById(R.id.multiply);
        buttonOFF = findViewById(R.id.off);

        View.OnClickListener numberListener = v -> {
            MaterialButton button = (MaterialButton) v;
            inputDisplay.append(button.getText());
        };

        button0.setOnClickListener(numberListener);
        button1.setOnClickListener(numberListener);
        button2.setOnClickListener(numberListener);
        button3.setOnClickListener(numberListener);
        button4.setOnClickListener(numberListener);
        button5.setOnClickListener(numberListener);
        button6.setOnClickListener(numberListener);
        button7.setOnClickListener(numberListener);
        button8.setOnClickListener(numberListener);
        button9.setOnClickListener(numberListener);

        buttonDot.setOnClickListener(v -> {
            String currentText = inputDisplay.getText().toString();
            if (!currentText.contains(".")) {
                inputDisplay.append(".");
            }
        });

        buttonAdd.setOnClickListener(v -> {
            allCalculations();
            currentSymbol = ADDITION;
            outputDisplay.setText(decimalFormat.format(firstValue) + "+");
            inputDisplay.setText("");
        });

        buttonSub.setOnClickListener(v -> {
            allCalculations();
            currentSymbol = SUBTRACTION;
            outputDisplay.setText(decimalFormat.format(firstValue) + "-");
            inputDisplay.setText("");
        });

        buttonMultiply.setOnClickListener(v -> {
            allCalculations();
            currentSymbol = MULTIPLICATION;
            outputDisplay.setText(decimalFormat.format(firstValue) + "×");
            inputDisplay.setText("");
        });

        buttonDivide.setOnClickListener(v -> {
            allCalculations();
            currentSymbol = DIVISION;
            outputDisplay.setText(decimalFormat.format(firstValue) + "/");
            inputDisplay.setText("");
        });

        buttonPercent.setOnClickListener(v -> {
            allCalculations();
            currentSymbol = PERCENT;
            outputDisplay.setText(decimalFormat.format(firstValue) + "%");
            inputDisplay.setText("");
        });

        buttonClear.setOnClickListener(v -> {
            if (inputDisplay.getText().length() > 0)
            {
                CharSequence currentText = inputDisplay.getText();
                inputDisplay.setText(currentText.subSequence(0, currentText.length() - 1));
            }
            else
            {
                firstValue = Double.NaN;
                secondValue = Double.NaN;
                inputDisplay.setText("");
                outputDisplay.setText("");
            }
        });

        buttonOFF.setOnClickListener(v -> finish());

        buttonEqual.setOnClickListener(v -> {
            allCalculations();
            if (!Double.isNaN(firstValue))
            {
                outputDisplay.setText(decimalFormat.format(firstValue));
                inputDisplay.setText("");
            }
            currentSymbol = '0';
        });
    }

    private void allCalculations() {
        String inputText = inputDisplay.getText().toString();

        if (inputText.isEmpty()) return;

        try
        {
            if (!Double.isNaN(firstValue))
            {
                secondValue = Double.parseDouble(inputText);
                inputDisplay.setText("");

                switch (currentSymbol)
                {
                    case ADDITION:
                        firstValue = firstValue + secondValue;
                        break;
                    case SUBTRACTION:
                        firstValue = firstValue - secondValue;
                        break;
                    case MULTIPLICATION:
                        firstValue = firstValue * secondValue;
                        break;
                    case DIVISION:
                        if (secondValue == 0)
                        {
                            outputDisplay.setText("Hata");
                            firstValue = Double.NaN;
                            return;
                        }
                        else
                        {
                            firstValue = firstValue / secondValue;
                        }
                        break;
                    case PERCENT:
                        firstValue = (firstValue * secondValue) / 100;
                        break;
                }
            }
            else
            {
                firstValue = Double.parseDouble(inputText);
            }
        }
        catch (Exception e)
        {
            outputDisplay.setText("Hata");
            firstValue = Double.NaN;
        }
    }
}
