package com.example.sistemkelolasiswa;

public class Siswa {
    public int id;
    public String nis, nama, kelas, jurusan;
    public double nilai;
    public Siswa(int id, String nis, String nama, String kelas, String jurusan, double nilai) {
        this.id = id; this.nis = nis; this.nama = nama; this.kelas = kelas; this.jurusan = jurusan; this.nilai = nilai;
    }
}
