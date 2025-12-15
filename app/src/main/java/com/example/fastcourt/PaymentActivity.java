package com.example.fastcourt;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fastcourt.api.ApiClient;
import com.example.fastcourt.api.ApiService;

import org.json.JSONObject;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PaymentActivity extends AppCompatActivity {

    private RadioGroup rgMetode;
    private Button btnKonfirmasi;

    private int idLapangan, totalHarga, idUser;
    private String nama, tanggal, jamMulai, jamSelesai;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        rgMetode = findViewById(R.id.rgMetode);
        btnKonfirmasi = findViewById(R.id.btnKonfirmasi);

        // Ambil data Intent
        Intent i = getIntent();
        idLapangan = i.getIntExtra("id_lapangan", -1);
        idUser = i.getIntExtra("id_user", -1);
        nama = i.getStringExtra("nama");
        tanggal = i.getStringExtra("tanggal");
        jamMulai = i.getStringExtra("jamMulai");
        jamSelesai = i.getStringExtra("jamSelesai");
        totalHarga = i.getIntExtra("totalHarga", 0);

        btnKonfirmasi.setOnClickListener(v -> prosesPembayaran());
    }

    private void prosesPembayaran() {

        int checkedId = rgMetode.getCheckedRadioButtonId();
        if (checkedId == -1) {
            Toast.makeText(this, "Pilih metode pembayaran!", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton rb = findViewById(checkedId);
        String metodePembayaran = rb.getText().toString();

        ProgressDialog loading = new ProgressDialog(this);
        loading.setMessage("Menyimpan reservasi...");
        loading.setCancelable(false);
        loading.show();

        ApiService api = ApiClient.getClient().create(ApiService.class);

        // STEP 1 → Insert Reservasi
        Call<ResponseBody> call = api.insertReservasi(
                idUser,
                idLapangan,
                nama,
                tanggal,
                jamMulai,
                jamSelesai
        );

        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                if (!response.isSuccessful()) {
                    loading.dismiss();
                    Toast.makeText(PaymentActivity.this, "Gagal memproses reservasi", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    String json = response.body().string();
                    JSONObject obj = new JSONObject(json);

                    int idReservasi = obj.getInt("id_reservasi");

                    // Generate kode booking unik
                    String kodeBooking = "FC" + System.currentTimeMillis();

                    // STEP 2 → Insert ke tabel barcode (PAKE idUser, BUKAN idReservasi)
                    insertBarcode(idUser, metodePembayaran, kodeBooking, loading);

                } catch (Exception e) {
                    loading.dismiss();
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                loading.dismiss();
                Toast.makeText(PaymentActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ================================
    // INSERT BARCODE
    // ================================
    private void insertBarcode(int idUser, String metode, String kodeBooking, ProgressDialog loading) {

        ApiService api = ApiClient.getClient().create(ApiService.class);

        Call<ResponseBody> call = api.insertBarcode(
                idUser,        // BENAR → PHP butuh user_id
                metode,
                totalHarga,
                kodeBooking
        );

        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                loading.dismiss();

                if (response.isSuccessful()) {

                    // Setelah barcode tersimpan → Pindah ke BarcodeActivity
                    Intent intent = new Intent(PaymentActivity.this, BarcodeActivity.class);
                    intent.putExtra("kode_booking", kodeBooking);
                    intent.putExtra("metode", metode);
                    intent.putExtra("total_harga", totalHarga);

                    startActivity(intent);
                    finish();

                } else {
                    Toast.makeText(PaymentActivity.this, "Gagal menyimpan barcode!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                loading.dismiss();
                Toast.makeText(PaymentActivity.this, "Error insert barcode: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
