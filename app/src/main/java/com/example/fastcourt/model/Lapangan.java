package com.example.fastcourt.model;

public class Lapangan {

    private String id;
    private String nama;
    private String alamat;

    // ✔ harga dalam bentuk integer
    private int harga_weekday;
    private int harga_weekend;

    private String gambar;
    private String jenis_olahraga;
    private String fasilitas;
    private String jam_buka;
    private String created_at;

    // ========================
    //  Getter & Setter Methods
    // ========================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    // -----------------------
    // ✔ Harga Weekday
    // -----------------------
    public int getHarga_weekday() {
        return harga_weekday;
    }

    public void setHarga_weekday(int harga_weekday) {
        this.harga_weekday = harga_weekday;
    }

    // -----------------------
    // ✔ Harga Weekend
    // -----------------------
    public int getHarga_weekend() {
        return harga_weekend;
    }

    public void setHarga_weekend(int harga_weekend) {
        this.harga_weekend = harga_weekend;
    }

    public String getGambar() {
        return gambar;
    }

    public void setGambar(String gambar) {
        this.gambar = gambar;
    }

    public String getJenis_olahraga() {
        return jenis_olahraga;
    }

    public void setJenis_olahraga(String jenis_olahraga) {
        this.jenis_olahraga = jenis_olahraga;
    }

    // Alias agar bisa dipanggil getJenis()
    public String getJenis() {
        return jenis_olahraga;
    }

    public String getFasilitas() {
        return fasilitas;
    }

    public void setFasilitas(String fasilitas) {
        this.fasilitas = fasilitas;
    }

    public String getJam_buka() {
        return jam_buka;
    }

    public void setJam_buka(String jam_buka) {
        this.jam_buka = jam_buka;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    // ========================
    //  URL Gambar (untuk Glide)
    // ========================
    public String getGambarUrl() {
        return "http://10.0.2.2/fastcourt_api/uploads/" + gambar;
        // ⚠ Jika pakai HP asli, ubah 10.0.2.2 menjadi IP WiFi laptop
    }
}
