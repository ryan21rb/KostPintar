package com.example.kostpintar;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;

// [OOP: Inheritance] -> MainActivity mewarisi sifat dari AppCompatActivity
public class MainActivity extends AppCompatActivity {

    EditText edtId, edtNama, edtKamar, edtStatus;
    Button btnSimpan, btnLihat, btnUpdate, btnHapus;
    TextView txtHasil;

    // [SOLID: Dependency Inversion] & [OOP: Abstraction]
    // Kita panggil Interface-nya, bukan file DB-nya langsung.
    private KostDataSource dataSource;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // [SOLID: Liskov Substitution] & [OOP: Polymorphism]
        // Objek 'dataSource' yang tipenya Interface bisa diisi dengan 'KostRepository'
        dataSource = new KostRepository(this);

        // Sambungkan Komponen UI
        edtId = findViewById(R.id.edtId);
        edtNama = findViewById(R.id.edtNama);
        edtKamar = findViewById(R.id.edtKamar);
        edtStatus = findViewById(R.id.edtStatus);

        btnSimpan = findViewById(R.id.btnSimpan);
        btnLihat = findViewById(R.id.btnLihat);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnHapus = findViewById(R.id.btnHapus);
        txtHasil = findViewById(R.id.txtHasil);

        // 1. [C]REATE - Menambahkan Data Baru
        // [SOLID: Single Responsibility] -> Tombol ini cuma punya satu tugas: Simpan data.
        btnSimpan.setOnClickListener(v -> {
            String nama = edtNama.getText().toString();
            String kamar = edtKamar.getText().toString();
            String status = edtStatus.getText().toString();

            if(nama.isEmpty() || kamar.isEmpty()) {
                Toast.makeText(this, "Isi data!", Toast.LENGTH_SHORT).show();
            } else {
                dataSource.tambahData(new Penghuni(0, nama, kamar, status));
                Toast.makeText(this, "Berhasil Disimpan", Toast.LENGTH_SHORT).show();
                bersihkan();
            }
        });

        // 2. [R]EAD - Membaca dan menampilkan datanyah
        // [SOLID: Open/Closed Principle]
        // Kita bisa nambah tombol 'Lihat' atau 'Update' tanpa ngerusak kode 'Simpan' yang sudah jadi.
        btnLihat.setOnClickListener(v -> {
            List<Penghuni> data = dataSource.ambilSemuaData();
            StringBuilder sb = new StringBuilder();
            for (Penghuni p : data) {
                sb.append("ID: ").append(p.getId()).append("\n")
                        .append("Nama: ").append(p.getNama()).append("\n")
                        .append("Kamar: ").append(p.getKamar()).append("\n")
                        .append("Status: ").append(p.getStatus()).append("\n")
                        .append("-------------------\n");
            }
            txtHasil.setText(sb.toString());
        });

        // 3. [U]PDATE - Mengubah Data yang Sudah Ada
        btnUpdate.setOnClickListener(v -> {
            String idStr = edtId.getText().toString();
            if(idStr.isEmpty()) {
                Toast.makeText(this, "Isi ID dulu!", Toast.LENGTH_SHORT).show();
                return;
            }
            int id = Integer.parseInt(idStr);
            String nama = edtNama.getText().toString();
            String kamar = edtKamar.getText().toString();
            String status = edtStatus.getText().toString();

            dataSource.updateData(new Penghuni(id, nama, kamar, status));
            Toast.makeText(this, "Data Diupdate", Toast.LENGTH_SHORT).show();
            bersihkan();
            btnLihat.performClick(); // Otomatis refresh list
        });

        // 4. [D]ELETE - Menghapus Data Berdasarkan ID
        btnHapus.setOnClickListener(v -> {
            String idStr = edtId.getText().toString();
            if(idStr.isEmpty()) {
                Toast.makeText(this, "Isi ID dulu!", Toast.LENGTH_SHORT).show();
                return;
            }
            dataSource.hapusData(Integer.parseInt(idStr));
            Toast.makeText(this, "Data Dihapus", Toast.LENGTH_SHORT).show();
            bersihkan();
            btnLihat.performClick();
        });
    }

    private void bersihkan() {
        edtId.setText(""); edtNama.setText(""); edtKamar.setText(""); edtStatus.setText("");
    }
}