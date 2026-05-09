package com.example.sistemkelolasiswa;

import android.app.*;
import android.content.Intent;
import android.os.*;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    EditText nis, nama, kelas, jurusan, nilai;
    TextView summary;
    Button simpan, clear;
    LinearLayout cardSummary;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        db = new DatabaseHelper(this);
        bind();
        updateSummary();

        simpan.setOnClickListener(v -> save());
        clear.setOnClickListener(v -> clearForm());
        
        // Navigasi ke Daftar Siswa (Tampilan Kartu)
        cardSummary.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DaftarSiswaActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateSummary();
    }

    void bind() {
        nis = findViewById(R.id.edtNis);
        nama = findViewById(R.id.edtNama);
        kelas = findViewById(R.id.edtKelas);
        jurusan = findViewById(R.id.edtJurusan);
        nilai = findViewById(R.id.edtNilai);
        summary = findViewById(R.id.txtSummary);
        simpan = findViewById(R.id.btnSimpan);
        clear = findViewById(R.id.btnClear);
        cardSummary = findViewById(R.id.cardSummary);
    }

    boolean validateInput() {
        if (nis.getText().toString().trim().isEmpty() || nama.getText().toString().trim().isEmpty() ||
            kelas.getText().toString().trim().isEmpty() || jurusan.getText().toString().trim().isEmpty() ||
            nilai.getText().toString().trim().isEmpty()) {
            toast("Semua field wajib diisi");
            return false;
        }
        return true;
    }

    void save() {
        if (!validateInput()) return;
        boolean ok = db.insert(nis.getText().toString(), nama.getText().toString(), kelas.getText().toString(),
            jurusan.getText().toString(), Double.parseDouble(nilai.getText().toString()));
        toast(ok ? "Data berhasil disimpan" : "Gagal menyimpan data");
        if (ok) {
            clearForm();
            updateSummary();
        }
    }

    void clearForm() {
        nis.setText("");
        nama.setText("");
        kelas.setText("");
        jurusan.setText("");
        nilai.setText("");
    }

    void updateSummary() {
        int count = db.search("").size();
        summary.setText("Total data: " + count + " siswa");
    }

    void toast(String m) {
        Toast.makeText(this, m, Toast.LENGTH_SHORT).show();
    }
}
