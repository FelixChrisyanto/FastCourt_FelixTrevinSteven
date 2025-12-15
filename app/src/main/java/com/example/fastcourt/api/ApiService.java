package com.example.fastcourt.api;

import com.example.fastcourt.model.LapanganResponse;
import com.example.fastcourt.model.Barcode;
import com.example.fastcourt.model.HistoryResponse;
import com.example.fastcourt.model.ResponseModel;
import com.example.fastcourt.api.UserResponse;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    // ============================
    // AUTH
    // ============================
    @FormUrlEncoded
    @POST("register.php")
    Call<UserResponse> registerUser(
            @Field("name") String name,
            @Field("email") String email,
            @Field("password") String password
    );

    @FormUrlEncoded
    @POST("approve_reservasi.php")
    Call<ResponseBody> approveReservasi(
            @Field("kode_booking") String kodeBooking
    );


    @FormUrlEncoded
    @POST("login.php")
    Call<UserResponse> loginUser(
            @Field("email") String email,
            @Field("password") String password
    );


    // ============================
    // INSERT RESERVASI
    // ============================
    @FormUrlEncoded
    @POST("reservasi.php?action=insert")
    Call<ResponseBody> insertReservasi(
            @Field("id_user") int idUser,
            @Field("id_lapangan") int idLapangan,
            @Field("nama_pemesan") String nama,
            @Field("tanggal") String tanggal,
            @Field("jam_mulai") String jamMulai,
            @Field("jam_selesai") String jamSelesai
    );


    // ============================
    // INSERT BARCODE
    // (di PaymentActivity sudah benar pakai user_id)
    // ============================
    @FormUrlEncoded
    @POST("insert_barcode.php")
    Call<ResponseBody> insertBarcode(
            @Field("user_id") int userId,
            @Field("metode") String metode,
            @Field("total_harga") int totalHarga,
            @Field("kode_booking") String kodeBooking
    );


    // ============================
    // APPROVE SCAN (CS/ADMIN)
    // ============================
    @FormUrlEncoded
    @POST("approve_scan.php")
    Call<ResponseModel> approveScan(
            @Field("id_reservasi") String idReservasi
    );


    // ============================
    // GET HISTORY RESERVASI DETAIL
    // ============================
    @GET("get_history.php")
    Call<HistoryResponse> getReservasiByUser(
            @Query("id_user") int idUser
    );


    // ============================
    // GET BARCODE LIST USER
    // ============================
    @GET("get_history_barcode.php")
    Call<List<Barcode>> getBarcode(
            @Query("id_user") int idUser
    );


    // ============================
    // GET LAPANGAN LIST
    // ============================
    @GET("get_lapangan.php")
    Call<LapanganResponse> getAllLapangan();

}
