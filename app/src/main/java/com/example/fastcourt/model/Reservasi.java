package com.example.fastcourt.model;

import com.google.gson.annotations.SerializedName;

public class Reservasi {

    @SerializedName("id_reservasi")
    private int id_reservasi;

    @SerializedName("id_user")
    private int id_user;

    @SerializedName("id_lapangan")
    private int id_lapangan;

    @SerializedName("nama_pemesan")
    private String nama_pemesan;

    @SerializedName("tanggal")
    private String tanggal;

    @SerializedName("jam_mulai")
    private String jam_mulai;

    @SerializedName("jam_selesai")
    private String jam_selesai;

    @SerializedName("total_harga")
    private int total_harga;

    @SerializedName("status")
    private String status;

    // Tambahan dari API
    @SerializedName("nama_lapangan")
    private String nama_lapangan;

    @SerializedName("gambar")
    private String gambar;

    public Reservasi() {}

    // ==== Getter ====

    public int getId_reservasi() {
        return id_reservasi;
    }

    public int getId_user() {
        return id_user;
    }

    public int getId_lapangan() {
        return id_lapangan;
    }

    public String getNama_pemesan() {
        return nama_pemesan;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getJam_mulai() {
        return jam_mulai;
    }

    public String getJam_selesai() {
        return jam_selesai;
    }

    public int getTotal_harga() {
        return total_harga;
    }

    public String getStatus() {
        return status;
    }

    public String getNama_lapangan() {
        return nama_lapangan;
    }

    public String getGambar() {
        return gambar;
    }

    // URL gambar
    public String getGambarUrl() {
        return "http://10.0.2.2/fastcourt_api/uploads/" + gambar;
    }
}
