package com.example.sistemkelolasiswa;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;
import android.util.Log;
import java.util.*;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "siswa.db";
    // Versi dinaikkan ke 5 untuk memastikan tabel di-reset dengan kolom 'nilai' yang baru
    private static final int DB_VERSION = 6;

    public DatabaseHelper(Context c) {
        super(c, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        try {
            // Membuat tabel dengan struktur lengkap
            db.execSQL("CREATE TABLE IF NOT EXISTS siswa(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nis TEXT NOT NULL, " +
                    "nama TEXT NOT NULL, " +
                    "kelas TEXT NOT NULL, " +
                    "jurusan TEXT NOT NULL, " +
                    "nilai REAL NOT NULL)");
        } catch (Exception e) {
            Log.e("DB_ERROR", "Gagal membuat tabel", e);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        // Menghapus tabel lama jika ada perubahan versi
        db.execSQL("DROP TABLE IF EXISTS siswa");
        onCreate(db);
    }

    public boolean insert(String nis, String nama, String kelas, String jurusan, double nilai) {
        try {
            SQLiteDatabase db = this.getWritableDatabase();
            ContentValues v = new ContentValues();
            v.put("nis", nis);
            v.put("nama", nama);
            v.put("kelas", kelas);
            v.put("jurusan", jurusan);
            v.put("nilai", nilai);

            long result = db.insert("siswa", null, v);
            return result != -1;
        } catch (Exception e) {
            Log.e("DB_ERROR", "Gagal insert data", e);
            return false;
        }
    }

    public boolean update(int id, String nis, String nama, String kelas, String jurusan, double nilai) {
        try {
            SQLiteDatabase db = this.getWritableDatabase();
            ContentValues v = new ContentValues();
            v.put("nis", nis);
            v.put("nama", nama);
            v.put("kelas", kelas);
            v.put("jurusan", jurusan);
            v.put("nilai", nilai);

            int result = db.update("siswa", v, "id=?", new String[]{String.valueOf(id)});
            return result > 0;
        } catch (Exception e) {
            Log.e("DB_ERROR", "Gagal update data", e);
            return false;
        }
    }

    public boolean delete(int id) {
        try {
            SQLiteDatabase db = this.getWritableDatabase();
            return db.delete("siswa", "id=?", new String[]{String.valueOf(id)}) > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public ArrayList<Siswa> search(String key) {
        ArrayList<Siswa> list = new ArrayList<>();
        try {
            SQLiteDatabase db = this.getReadableDatabase();
            String like = "%" + key + "%";
            Cursor c;

            if (key.trim().isEmpty()) {
                c = db.rawQuery("SELECT * FROM siswa ORDER BY id DESC", null);
            } else {
                c = db.rawQuery("SELECT * FROM siswa WHERE nis LIKE ? OR nama LIKE ? OR kelas LIKE ? OR jurusan LIKE ? ORDER BY id DESC",
                    new String[]{like, like, like, like});
            }

            while (c.moveToNext()) {
                list.add(new Siswa(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2),
                    c.getString(3),
                    c.getString(4),
                    c.getDouble(5)
                ));
            }
            c.close();
        } catch (Exception e) {
            Log.e("DB_ERROR", "Gagal search data", e);
        }
        return list;
    }
}
