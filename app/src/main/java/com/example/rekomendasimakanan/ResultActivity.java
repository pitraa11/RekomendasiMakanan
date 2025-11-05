package com.example.rekomendasimakanan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.rekomendasimakanan.adapter.MakananAdapter;
import com.example.rekomendasimakanan.model.Makanan;

import java.util.ArrayList;
import java.util.List;

public class ResultActivity extends AppCompatActivity {

    TextView tvHeaderResult;
    ListView listViewMakanan;
    Button btnCariLagi;

    List<Makanan> semuaMakanan = new ArrayList<>();
    List<Makanan> hasilFilter = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvHeaderResult = findViewById(R.id.tvHeaderResult);
        listViewMakanan = findViewById(R.id.listViewMakanan);
        btnCariLagi = findViewById(R.id.btnCariLagi);

        // Ambil data dari Intent
        Intent intent = getIntent();
        int budget = intent.getIntExtra("budget", 0);
        String mood = intent.getStringExtra("mood");

        tvHeaderResult.setText("Hasil Rekomendasi\nMood: " + mood + " | Budget: Rp" + budget);

        // Isi daftar semua makanan (dummy)
        isiDataMakanan();

        // Filter berdasarkan budget
        hasilFilter.clear();
        for (Makanan m : semuaMakanan) {
            if (m.getHarga() <= budget) {
                // Tambahkan deskripsi berdasarkan mood
                String deskripsiBaru = m.getDeskripsi() + " Cocok saat kamu merasa " + mood.toLowerCase() + ".";
                hasilFilter.add(new Makanan(m.getNama(), m.getHarga(), deskripsiBaru));
            }
        }

        // Jika tidak ada hasil
        if (hasilFilter.isEmpty()) {
            hasilFilter.add(new Makanan(
                    "Tidak ada makanan cocok",
                    0,
                    "Coba naikin budget kamu atau ubah mood."
            ));
        }

        // Tampilkan hasil ke ListView
        MakananAdapter adapter = new MakananAdapter(this, hasilFilter);
        listViewMakanan.setAdapter(adapter);

        // Tombol untuk kembali cari lagi
        btnCariLagi.setOnClickListener(v -> {
            Intent i = new Intent(ResultActivity.this, InputActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
            finish();
        });
    }

    // Data dummy makanan
    private void isiDataMakanan() {
        semuaMakanan.add(new Makanan("Nasi Goreng", 15000, "Porsinya mengenyangkan dan cepat disajikan."));
        semuaMakanan.add(new Makanan("Mie Instan Telur", 10000, "Murah meriah untuk akhir bulan."));
        semuaMakanan.add(new Makanan("Ayam Geprek", 18000, "Pedasnya bisa naikin mood kamu."));
        semuaMakanan.add(new Makanan("Sate Padang", 20000, "Kuah kentalnya bikin lahap."));
        semuaMakanan.add(new Makanan("Seblak", 12000, "Cocok dimakan pas hujan."));
        semuaMakanan.add(new Makanan("Es Teh Manis + Gorengan", 8000, "Teman santai ngobrol sama teman."));
        semuaMakanan.add(new Makanan("Nasi Padang", 22000, "Lauk lengkap bikin semangat."));
    }
}
