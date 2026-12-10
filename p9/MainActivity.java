
package com.example.p9;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        result = findViewById(R.id.Result);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnSub = findViewById(R.id.btnSub);
        Button btnMul = findViewById(R.id.btnMul);
        Button btnDiv = findViewById(R.id.btnDiv);
        Button btnMod = findViewById(R.id.btnMod);

        btnAdd.setOnClickListener(v -> calculate("+"));
        btnSub.setOnClickListener(v -> calculate("-"));
        btnMul.setOnClickListener(v -> calculate("*"));
        btnDiv.setOnClickListener(v -> calculate("/"));
        btnMod.setOnClickListener(v -> calculate("%"));
    }

    private void calculate(String operator) {

        String first = num1.getText().toString().trim();
        String second = num2.getText().toString().trim();

        if (first.isEmpty() || second.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double a = Double.parseDouble(first);
            double b = Double.parseDouble(second);

            double answer = 0;

            switch (operator) {
                case "+":
                    answer = a + b;
                    break;

                case "-":
                    answer = a - b;
                    break;

                case "*":
                    answer = a * b;
                    break;

                case "/":
                    if (b == 0) {
                        result.setText("Cannot divide by zero");
                        return;
                    }
                    answer = a / b;
                    break;

                case "%":
                    if (b == 0) {
                        result.setText("Cannot calculate modulo by zero");
                        return;
                    }
                    answer = a % b;
                    break;
            }

            result.setText("Result : " + answer);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
