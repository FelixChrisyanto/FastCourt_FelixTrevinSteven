package com.example.fastcourt.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "lapangan")
public class LapanganEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nama;
    private String alamat;
    private String harga;
    private int gambar;
    private String jenisOlahraga;
    private String fasilitas;
    private String jamBuka;

    // ✅ Constructor lengkap
    public LapanganEntity(String nama, String alamat, String harga, int gambar,
                          String jenisOlahraga, String fasilitas, String jamBuka) {
        this.nama = nama;
        this.alamat = alamat;
        this.harga = harga;
        this.gambar = gambar;
        this.jenisOlahraga = jenisOlahraga;
        this.fasilitas = fasilitas;
        this.jamBuka = jamBuka;
    }

    // ✅ Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
    public String getHarga() { return harga; }
    public int getGambar() { return gambar; }
    public String getJenisOlahraga() { return jenisOlahraga; }
    public String getFasilitas() { return fasilitas; }
    public String getJamBuka() { return jamBuka; }
}
