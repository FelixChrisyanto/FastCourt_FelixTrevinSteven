package com.example.fastcourt.model;

public class Barcode {

    private int id_barcode;
    private int id_reservasi;
    private String metode_pembayaran;
    private int total_harga;
    private String kode_booking;
    private String status;

    public int getId_barcode() {
        return id_barcode;
    }

    public int getId_reservasi() {
        return id_reservasi;
    }

    public String getMetode_pembayaran() {
        return metode_pembayaran;
    }

    public int getTotal_harga() {
        return total_harga;
    }

    public String getKode_booking() {
        return kode_booking;
    }

    public String getStatus() {
        return status;
    }
}
