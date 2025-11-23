package com.example.project6_kalkulatorsederhana;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    private TextView textHitung, textHasil;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        textHitung = findViewById(R.id.soalMAT);
        textHasil = findViewById(R.id.hasil);
        btnBack = findViewById(R.id.back);

        Intent intent = getIntent();

        // ambil operasi
        String hitung = intent.getStringExtra(MainActivity.EXTRA_HITUNG);
        double hasil = intent.getDoubleExtra(MainActivity.EXTRA_HASIL, 0);

        // tampilkan operasi
        textHitung.setText(hitung + " =");

        // jika pembagian → pakai double
        if (hitung.contains("/")) {
            textHasil.setText(String.valueOf(hasil));
        }
        else {
            textHasil.setText(String.valueOf((int) hasil));
        }

        // tombol back/kembali ke halaman 1
        btnBack.setOnClickListener(v -> finish());
    }
}
