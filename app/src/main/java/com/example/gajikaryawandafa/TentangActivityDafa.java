package com.example.gajikaryawandafa;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;

public class TentangActivityDafa extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tentang_dafa);

        Button btnKembali = findViewById(R.id.btn_kembali_tentang_dafa);

        btnKembali.setOnClickListener(v -> finish());
    }
}