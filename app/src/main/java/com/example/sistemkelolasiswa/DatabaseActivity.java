package com.example.sistemkelolasiswa;

import android.app.*;
import android.os.*;
import android.view.*;
import android.widget.*;
import java.util.*;

public class DatabaseActivity extends Activity {
    LinearLayout containerData;
    TextView txtCount;
    DatabaseHelper db;
    ImageView btnBack;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_database);
        
        db = new DatabaseHelper(this);
        containerData = findViewById(R.id.containerData);
        txtCount = findViewById(R.id.txtCount);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        loadDatabase();
    }

    void loadDatabase() {
        containerData.removeAllViews();
        ArrayList<Siswa> list = db.search(""); // Ambil semua data
        txtCount.setText("Total: " + list.size() + " data tersimpan");

        for (int i = 0; i < list.size(); i++) {
            Siswa s = list.get(i);
            View v = getLayoutInflater().inflate(R.layout.item_siswa_table, null);
            
            TextView no = v.findViewById(R.id.txtNo);
            TextView nis = v.findViewById(R.id.txtNis);
            TextView nama = v.findViewById(R.id.txtNama);
            TextView kelas = v.findViewById(R.id.txtKelas);
            ImageView edit = v.findViewById(R.id.btnEdit);
            ImageView hapus = v.findViewById(R.id.btnHapus);

            no.setText(String.valueOf(i + 1));
            nis.setText(s.nis);
            nama.setText(s.nama);
            kelas.setText(s.kelas);

            // Kita gunakan item_siswa_table yang sudah ada agar konsisten
            edit.setOnClickListener(view -> {
                // Sederhananya tampilkan detail lengkap atau edit
                Toast.makeText(this, "Detail: " + s.nama + " (" + s.jurusan + ")", Toast.LENGTH_SHORT).show();
            });

            hapus.setOnClickListener(view -> {
                if (db.delete(s.id)) {
                    loadDatabase();
                    Toast.makeText(this, "Data dihapus", Toast.LENGTH_SHORT).show();
                }
            });

            containerData.addView(v);
        }
    }
}
