package com.example.rekomendasimakanan;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class InputActivity extends AppCompatActivity {

    EditText etBudget;
    Spinner spinnerMood;
    Button btnCari;

    String[] moodList = {
            "Senang",
            "Sedih",
            "Lelah",
            "Ingin cepat",
            "Santai"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        etBudget = findViewById(R.id.etBudget);
        spinnerMood = findViewById(R.id.spinnerMood);
        btnCari = findViewById(R.id.btnCari);

        // Isi spinner mood
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                moodList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMood.setAdapter(adapter);

        btnCari.setOnClickListener(v -> {
            String budgetStr = etBudget.getText().toString().trim();
            if (TextUtils.isEmpty(budgetStr)) {
                Toast.makeText(this, "Budget belum diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            int budget = Integer.parseInt(budgetStr);
            String mood = spinnerMood.getSelectedItem().toString();

            Intent intent = new Intent(InputActivity.this, ResultActivity.class);
            intent.putExtra("budget", budget);
            intent.putExtra("mood", mood);
            startActivity(intent);
        });
    }
}
