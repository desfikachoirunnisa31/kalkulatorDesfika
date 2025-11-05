package com.informatika.kalkulatordesfika;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText editTextNumber1, editTextNumber2;
    Button buttonAdd, buttonSub, buttonMul, buttonDiv;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNumber1 = findViewById(R.id.editTextNumber1);
        editTextNumber2 = findViewById(R.id.editTextNumber2);
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonSub = findViewById(R.id.buttonSub);
        buttonMul = findViewById(R.id.buttonMul);
        buttonDiv = findViewById(R.id.buttonDiv);
        textResult = findViewById(R.id.textResult);

        buttonAdd.setOnClickListener(v -> hitung("+"));
        buttonSub.setOnClickListener(v -> hitung("-"));
        buttonMul.setOnClickListener(v -> hitung("*"));
        buttonDiv.setOnClickListener(v -> hitung("/"));
    }

    private void hitung(String operator) {
        String num1Str = editTextNumber1.getText().toString();
        String num2Str = editTextNumber2.getText().toString();

        if (num1Str.isEmpty() || num2Str.isEmpty()) {
            Toast.makeText(this, "Masukkan kedua angka", Toast.LENGTH_SHORT).show();
            return;
        }

        double num1 = Double.parseDouble(num1Str);
        double num2 = Double.parseDouble(num2Str);
        double hasil = 0;

        switch (operator) {
            case "+": hasil = num1 + num2; break;
            case "-": hasil = num1 - num2; break;
            case "*": hasil = num1 * num2; break;
            case "/":
                if (num2 == 0) {
                    Toast.makeText(this, "Tidak bisa dibagi 0", Toast.LENGTH_SHORT).show();
                    return;
                }
                hasil = num1 / num2;
                break;
        }

        textResult.setText("Hasil: " + hasil);
    }
}
