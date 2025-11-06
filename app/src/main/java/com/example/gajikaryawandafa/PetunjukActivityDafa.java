package com.example.gajikaryawandafa;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;

public class PetunjukActivityDafa extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_petunjuk_dafa);

        Button btnKembali = findViewById(R.id.btn_kembali_petunjuk_dafa);

        btnKembali.setOnClickListener(v -> finish());
    }
}