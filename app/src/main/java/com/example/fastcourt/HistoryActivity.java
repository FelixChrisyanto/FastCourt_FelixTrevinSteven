package com.example.fastcourt;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fastcourt.adapter.ReservasiAdapter;
import com.example.fastcourt.api.ApiClient;
import com.example.fastcourt.api.ApiService;
import com.example.fastcourt.model.HistoryResponse;
import com.example.fastcourt.model.Reservasi;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HistoryActivity extends AppCompatActivity {

    private RecyclerView rvHistory;
    private ReservasiAdapter adapter;
    private TextView tvTotalHarga;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Riwayat Reservasi");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        rvHistory = findViewById(R.id.rvHistory);
        tvTotalHarga = findViewById(R.id.tvTotalHarga);

        rvHistory.setLayoutManager(new LinearLayoutManager(this));

        loadHistory();
    }

    private void loadHistory() {

        SharedPreferences pref = getSharedPreferences("USER_SESSION", MODE_PRIVATE);
        int idUser = pref.getInt("id_user", -1);

        if (idUser == -1) {
            Toast.makeText(this, "User ID tidak ditemukan", Toast.LENGTH_SHORT).show();
            return;
        }

        ApiService api = ApiClient.getClient().create(ApiService.class);
        Call<HistoryResponse> call = api.getReservasiByUser(idUser);

        call.enqueue(new Callback<HistoryResponse>() {
            @Override
            public void onResponse(Call<HistoryResponse> call, Response<HistoryResponse> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(HistoryActivity.this, "Gagal memuat data", Toast.LENGTH_SHORT).show();
                    return;
                }

                HistoryResponse res = response.body();

                if (!res.isSuccess()) {
                    Toast.makeText(HistoryActivity.this, "Tidak ada data", Toast.LENGTH_SHORT).show();
                    return;
                }

                List<Reservasi> data = res.getData();

                adapter = new ReservasiAdapter(data);
                rvHistory.setAdapter(adapter);

                int total = 0;
                for (Reservasi r : data) {
                    total += r.getTotal_harga();
                }

                tvTotalHarga.setText("Total: Rp " + total);
            }

            @Override
            public void onFailure(Call<HistoryResponse> call, Throwable t) {
                Toast.makeText(HistoryActivity.this, "Kesalahan jaringan", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        goToDashboard();
        return true;
    }

    @Override
    public void onBackPressed() {
        goToDashboard();
    }

    private void goToDashboard() {
        Intent intent = new Intent(HistoryActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
