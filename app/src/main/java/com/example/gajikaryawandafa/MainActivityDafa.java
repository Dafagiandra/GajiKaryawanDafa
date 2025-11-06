package com.example.gajikaryawandafa;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import androidx.cardview.widget.CardView;
import android.widget.Button;

public class MainActivityDafa extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_dafa);

        CardView cardGaji = findViewById(R.id.card_gaji_dafa);
        CardView cardPetunjuk = findViewById(R.id.card_petunjuk_dafa);
        CardView cardTentang = findViewById(R.id.card_tentang_dafa);
        CardView cardExit = findViewById(R.id.card_exit_dafa);

        cardGaji.setOnClickListener(v -> {
            Intent intent = new Intent(this, GajiActivityDafa.class);
            startActivity(intent);
        });

        cardPetunjuk.setOnClickListener(v -> {
            Intent intent = new Intent(this, PetunjukActivityDafa.class);
            startActivity(intent);
        });

        cardTentang.setOnClickListener(v -> {
            Intent intent = new Intent(this, TentangActivityDafa.class);
            startActivity(intent);
        });

        cardExit.setOnClickListener(v -> {
            finishAffinity();
        });
    }
}