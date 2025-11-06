package com.example.gajikaryawandafa;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.text.NumberFormat;
import java.util.Locale;

public class GajiActivityDafa extends AppCompatActivity {

    EditText etNIK, etNama, etGajiPokok, etTunjanganJabatan, etHariKerja;
    TextView tvMakan, tvTransport, tvKotor, tvBersih;
    Button btnHitung, btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gaji_dafa);

        etNIK = findViewById(R.id.et_nik_dafa);
        etNama = findViewById(R.id.et_nama_dafa);
        etGajiPokok = findViewById(R.id.et_gaji_pokok_dafa);
        etTunjanganJabatan = findViewById(R.id.et_tunjangan_jabatan_dafa);
        etHariKerja = findViewById(R.id.et_hari_kerja_dafa);

        tvMakan = findViewById(R.id.tv_makan_dafa);
        tvTransport = findViewById(R.id.tv_transport_dafa);
        tvKotor = findViewById(R.id.tv_kotor_dafa);
        tvBersih = findViewById(R.id.tv_bersih_dafa);

        btnHitung = findViewById(R.id.btn_hitung_dafa);
        btnKembali = findViewById(R.id.btn_kembali_dafa);

        btnHitung.setOnClickListener(v -> hitungGaji());
        btnKembali.setOnClickListener(v -> finish());
    }

    private void hitungGaji() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));

        try {
            double gajiPokok = Double.parseDouble(etGajiPokok.getText().toString());
            double tunjanganJabatan = Double.parseDouble(etTunjanganJabatan.getText().toString());
            int hariKerja = Integer.parseInt(etHariKerja.getText().toString());

            double tunjanganMakan = hariKerja * 10000.0;
            double tunjanganTransport = hariKerja * 5000.0;

            double gajiKotor = gajiPokok + tunjanganJabatan + tunjanganMakan + tunjanganTransport;

            double pajak = gajiKotor * 0.10;

            double gajiBersih = gajiKotor - pajak;

            tvMakan.setText("Tunjangan Makan: " + nf.format(tunjanganMakan));
            tvTransport.setText("Tunjangan Transport: " + nf.format(tunjanganTransport));
            tvKotor.setText("Gaji Kotor: " + nf.format(gajiKotor));
            tvBersih.setText("Gaji Bersih: " + nf.format(gajiBersih));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Mohon lengkapi semua input data angka yang wajib.", Toast.LENGTH_LONG).show();
        }
    }
}