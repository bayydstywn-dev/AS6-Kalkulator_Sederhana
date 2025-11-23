package com.example.project6_kalkulatorsederhana;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;



public class MainActivity extends AppCompatActivity {

    private EditText EditNum1, EditNum2;
    public static final String EXTRA_HITUNG = "HITUNG";
    public static final String EXTRA_HASIL = "HASIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditNum1 = findViewById(R.id.num1);
        EditNum2 = findViewById(R.id.num2);

        Button btnTambah = findViewById(R.id.btn_tambah);
        Button btnKurang = findViewById(R.id.btn_kurang);
        Button btnKali = findViewById(R.id.btn_kali);
        Button btnBagi = findViewById(R.id.btn_bagi);

        btnTambah.setOnClickListener(v -> tambah());
        btnKurang.setOnClickListener(v -> kurang());
        btnKali.setOnClickListener(v -> kali());
        btnBagi.setOnClickListener(v -> bagi());

        if (EditNum1.getText().toString().isEmpty() || EditNum2.getText().toString().isEmpty()) {
            Toast.makeText(this, "Harap isi kedua bilangan!", Toast.LENGTH_SHORT).show();
            return;
        }

    }

    public void tambah() {
        int bil1 = Integer.parseInt(EditNum1.getText().toString());
        int bil2 = Integer.parseInt(EditNum2.getText().toString());
        int hasil = bil1 + bil2;
        openSecond(bil1 + "+" + bil2, hasil);
    }

    public void kurang() {
        int bil1 = Integer.parseInt(EditNum1.getText().toString());
        int bil2 = Integer.parseInt(EditNum2.getText().toString());
        int hasil = bil1 - bil2;
        openSecond(bil1 + "-" + bil2, hasil);
    }

    public void kali() {
        int bil1 = Integer.parseInt(EditNum1.getText().toString());
        int bil2 = Integer.parseInt(EditNum2.getText().toString());
        int hasil = bil1 * bil2;
        openSecond(bil1 + "*" + bil2, hasil);
    }

    public void bagi() {
        double bil1 = Double.parseDouble(EditNum1.getText().toString());
        double bil2 = Double.parseDouble(EditNum2.getText().toString());
        double hasil = bil1 / bil2;
        openSecond(bil1 + "/" + bil2, hasil);
    }

    private void openSecond(String hitung, double hasil) {
        Intent intent = new Intent(MainActivity.this, MainActivity2.class);
        intent.putExtra(EXTRA_HITUNG, hitung);
        intent.putExtra(EXTRA_HASIL, hasil);
        startActivity(intent);
    }
}
