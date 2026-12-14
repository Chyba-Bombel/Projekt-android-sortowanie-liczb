package com.example.kolejnyprojekt;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final int[] numbers = new int[10];
    private EditText numbersEditText;
    private TextView resultTextView;
    private TextView errorTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        numbersEditText = findViewById(R.id.numbersEditText);
        resultTextView = findViewById(R.id.resultTextView);
        errorTextView = findViewById(R.id.errorTextView);
        Button sortButton = findViewById(R.id.sortButton);
        Button clearButton = findViewById(R.id.clearButton);

        sortButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sortNumbers();
            }
        });

        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                numbersEditText.setText("");
                resultTextView.setText("");
                errorTextView.setText("");
            }
        });
    }

    private void sortNumbers() {
        String input = numbersEditText.getText().toString().trim();
        errorTextView.setText("");
        resultTextView.setText("");

        if (input.isEmpty()) {
            errorTextView.setText("Pole nie może być puste.");
            return;
        }

        String[] parts = input.split("[,\\s]+");
        if (parts.length != 10) {
            errorTextView.setText("Podaj dokładnie 10 liczb.");
            return;
        }

        for (int i = 0; i < numbers.length; i++) {
            try {
                numbers[i] = Integer.parseInt(parts[i]);
            } catch (NumberFormatException exception) {
                errorTextView.setText("Wszystkie wartości muszą być poprawnymi liczbami całkowitymi.");
                return;
            }
        }

        bubbleSort(numbers);
        resultTextView.setText(formatNumbers(numbers));
    }

    private void bubbleSort(int[] values) {
        for (int i = 0; i < values.length - 1; i++) {
            for (int j = 0; j < values.length - i - 1; j++) {
                if (values[j] < values[j + 1]) {
                    int temporary = values[j];
                    values[j] = values[j + 1];
                    values[j + 1] = temporary;
                }
            }
        }
    }

    private String formatNumbers(int[] values) {
        StringBuilder formatted = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            formatted.append(values[i]);
            if (i < values.length - 1) {
                formatted.append(", ");
            }
        }
        return formatted.toString();
    }
}