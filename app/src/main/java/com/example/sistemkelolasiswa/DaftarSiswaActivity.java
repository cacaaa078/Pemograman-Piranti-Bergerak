package com.example.sistemkelolasiswa;

import android.app.*;
import android.os.*;
import android.view.*;
import android.widget.*;
import java.util.*;

public class DaftarSiswaActivity extends Activity {
    LinearLayout listContainer;
    TextView txtCount;
    DatabaseHelper db;
    ImageView btnBack;
    View btnSearch;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_daftar_siswa);
        db = new DatabaseHelper(this);
        
        listContainer = findViewById(R.id.listContainer);
        txtCount = findViewById(R.id.txtCount);
        btnBack = findViewById(R.id.btnBack);
        btnSearch = findViewById(R.id.btnSearch);

        btnBack.setOnClickListener(v -> finish());
        btnSearch.setOnClickListener(v -> showSearchDialog());

        loadData("");
    }

    // Fungsi untuk mengambil data dari database dan menampilkannya ke tabel
    void loadData(String query) {
        listContainer.removeAllViews();
        ArrayList<Siswa> list = db.search(query);
        txtCount.setText(list.size() + " data siswa");

        for (int i = 0; i < list.size(); i++) {
            Siswa s = list.get(i);
            // Mengambil layout item (baris) yang sudah kita desain
            View v = getLayoutInflater().inflate(R.layout.item_siswa_table, null);
            
            TextView no = v.findViewById(R.id.txtNo);
            TextView nis = v.findViewById(R.id.txtNis);
            TextView nama = v.findViewById(R.id.txtNama);
            TextView kelas = v.findViewById(R.id.txtKelas);
            ImageView edit = v.findViewById(R.id.btnEdit);
            ImageView hapus = v.findViewById(R.id.btnHapus);

            // Mengisi data ke dalam komponen UI
            no.setText(String.valueOf(i + 1));
            nis.setText(s.nis);
            nama.setText(s.nama);
            kelas.setText(s.kelas);

            // Aksi tombol Edit
            edit.setOnClickListener(view -> showEditDialog(s));
            
            // Aksi tombol Hapus
            hapus.setOnClickListener(view -> showDeleteConfirm(s));

            listContainer.addView(v);
        }
    }

    void showSearchDialog() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Cari Siswa");
        final EditText input = new EditText(this);
        input.setHint("Ketik nama atau NIS...");
        input.setPadding(50, 40, 50, 40);
        b.setView(input);
        b.setPositiveButton("Cari", (d, w) -> loadData(input.getText().toString()));
        b.setNegativeButton("Reset", (d, w) -> loadData(""));
        b.show();
    }

    void showDeleteConfirm(Siswa s) {
        new AlertDialog.Builder(this)
            .setTitle("Hapus Data")
            .setMessage("Apakah Anda yakin ingin menghapus data " + s.nama + "?")
            .setPositiveButton("Hapus", (d, w) -> {
                if (db.delete(s.id)) {
                    Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
                    loadData(""); // Refresh list
                }
            })
            .setNegativeButton("Batal", null)
            .show();
    }

    void showEditDialog(Siswa s) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        View v = getLayoutInflater().inflate(R.layout.activity_main, null);
        
        // Sembunyikan elemen yang tidak perlu di dialog edit
        v.findViewById(R.id.cardSummary).setVisibility(View.GONE);
        v.findViewById(R.id.btnClear).setVisibility(View.GONE);
        ((TextView)v.findViewById(R.id.btnSimpan)).setText("Update Data");
        
        EditText eNis = v.findViewById(R.id.edtNis);
        EditText eNama = v.findViewById(R.id.edtNama);
        EditText eKelas = v.findViewById(R.id.edtKelas);
        EditText eJurusan = v.findViewById(R.id.edtJurusan);
        EditText eNilai = v.findViewById(R.id.edtNilai);
        Button btnSave = v.findViewById(R.id.btnSimpan);

        // Isi form dengan data lama
        eNis.setText(s.nis);
        eNama.setText(s.nama);
        eKelas.setText(s.kelas);
        eJurusan.setText(s.jurusan);
        eNilai.setText(String.valueOf(s.nilai));

        AlertDialog dialog = b.setView(v).create();
        btnSave.setOnClickListener(view -> {
            boolean ok = db.update(s.id, eNis.getText().toString(), eNama.getText().toString(), 
                eKelas.getText().toString(), eJurusan.getText().toString(), 
                Double.parseDouble(eNilai.getText().toString()));
            if (ok) {
                Toast.makeText(this, "Data berhasil diupdate", Toast.LENGTH_SHORT).show();
                loadData(""); // Refresh list
                dialog.dismiss();
            }
        });
        dialog.show();
    }
}
