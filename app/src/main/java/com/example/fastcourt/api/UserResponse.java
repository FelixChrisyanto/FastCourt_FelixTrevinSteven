package com.example.fastcourt.api;

import com.google.gson.annotations.SerializedName;

public class UserResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("id_user")
    private Integer idUser; // pakai Integer agar aman jika null

    @SerializedName("nama")
    private String nama;

    @SerializedName("email")
    private String email;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message != null ? message : "";
    }

    public Integer getIdUser() {
        return idUser != null ? idUser : -1;
    }

    public String getNama() {
        return nama != null ? nama : "";
    }

    public String getEmail() {
        return email != null ? email : "";
    }

    // Tambahan Setter (opsional tetapi penting jika suatu API butuh)
    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
