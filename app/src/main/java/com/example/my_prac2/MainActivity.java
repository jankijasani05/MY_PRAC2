package com.example.my_prac2;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.my_prac2.R;

import java.util.ArrayList;
public class MainActivity extends AppCompatActivity {
    EditText Textbox1, Textbox2;
    Button button1, button2, button3, button4, button5, button6;
    TextView result;
    ArrayList<String> history = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Textbox1 = findViewById(R.id.Textbox1);
        Textbox2 = findViewById(R.id.Textbox2);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);
        result = findViewById(R.id.result);
        // Addition
        button1.setOnClickListener(v -> {
            int a = Integer.parseInt(Textbox1.getText().toString());
            int b = Integer.parseInt(Textbox2.getText().toString());
            int ans = a + b;
            result.setText("Sum = " + ans);
            history.add(a + " + " + b + " = " + ans);
        });
        // Subtraction
        button2.setOnClickListener(v -> {
            int a = Integer.parseInt(Textbox1.getText().toString());
            int b = Integer.parseInt(Textbox2.getText().toString());
            int ans = a - b;
            result.setText("Difference = " + ans);
            history.add(a + " - " + b + " = " + ans);
        });
        // Multiply
        button3.setOnClickListener(v -> {
            int a = Integer.parseInt(Textbox1.getText().toString());
            int b = Integer.parseInt(Textbox2.getText().toString());
            int ans = a * b;
            result.setText("Product = " + ans);
            history.add(a + " * " + b + " = " + ans);
        });
        // Divide
        button4.setOnClickListener(v -> {
            int a = Integer.parseInt(Textbox1.getText().toString());
            int b = Integer.parseInt(Textbox2.getText().toString());
            int ans = a / b;
            result.setText("Quotient = " + ans);
            history.add(a + " / " + b + " = " + ans);
        });
        // Show History
        button5.setOnClickListener(v -> {
            if (history.isEmpty()) {
                result.setText("No history");
            } else {
                String text = "";
                for (String item : history) {
                    text = text + item + "\n";
                }
                result.setText(text);
            }
        });
        // Clear History
        button6.setOnClickListener(v -> {
            history.clear();
            result.setText("History cleared");
        });
    }
}