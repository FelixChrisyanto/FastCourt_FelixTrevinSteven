package com.example.fastcourt;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.AdapterView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fastcourt.adapter.LapanganAdapter;
import com.example.fastcourt.api.ApiClient;
import com.example.fastcourt.api.ApiService;
import com.example.fastcourt.model.Lapangan;
import com.example.fastcourt.model.LapanganResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import android.util.Log;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvLapangan;
    private LapanganAdapter adapter;
    private List<Lapangan> lapanganList, filteredList;
    private ImageView ivProfile;
    private Spinner spinnerCabang;
    private EditText etSearch;

    // 🔹 TextView untuk Welcome Name
    private TextView tvWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            getSupportActionBar().setHomeButtonEnabled(false);
        }

        // 🔹 Inisialisasi view
        rvLapangan = findViewById(R.id.rvLapangan);
        ivProfile = findViewById(R.id.ivProfile);
        spinnerCabang = findViewById(R.id.spinnerCabang);
        etSearch = findViewById(R.id.etSearch);
        tvWelcome = findViewById(R.id.tvWelcome);  // <- ambil dari XML
        rvLapangan.setLayoutManager(new LinearLayoutManager(this));

        // 🔥 AMBIL NAMA DARI SESSION
        SharedPreferences prefs = getSharedPreferences("USER_SESSION", MODE_PRIVATE);
        String namaPengguna = prefs.getString("nama", "Pengguna");

        // 🔥 SET TEKS WELCOME
        tvWelcome.setText("Welcome to FastCourt, " + namaPengguna + " 👋");

        // 🔹 Spinner cabang olahraga
        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(
                this, R.array.cabang_olahraga, android.R.layout.simple_spinner_item);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCabang.setAdapter(spinnerAdapter);

        // 🔹 Inisialisasi list
        lapanganList = new ArrayList<>();
        filteredList = new ArrayList<>();
        adapter = new LapanganAdapter(filteredList);
        rvLapangan.setAdapter(adapter);

        loadLapanganFromAPI();

        // 🔹 Fitur pencarian realtime
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterData(s.toString(), spinnerCabang.getSelectedItem().toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        // 🔹 Filter spinner
        spinnerCabang.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                filterData(etSearch.getText().toString(), parent.getItemAtPosition(position).toString());
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        // 🔹 Menu profile
        ivProfile.setOnClickListener(v -> showProfileMenu());
    }

    private void loadLapanganFromAPI() {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);

        apiService.getAllLapangan().enqueue(new Callback<LapanganResponse>() {
            @Override
            public void onResponse(Call<LapanganResponse> call, Response<LapanganResponse> response) {

                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    lapanganList.clear();
                    lapanganList.addAll(response.body().getLapangan());
                    filteredList.clear();
                    filteredList.addAll(lapanganList);
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(MainActivity.this, "Gagal memuat data lapangan", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LapanganResponse> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void filterData(String query, String cabangDipilih) {
        filteredList.clear();
        String q = (query == null) ? "" : query.toLowerCase(Locale.getDefault());
        String cab = (cabangDipilih == null) ? "Semua" : cabangDipilih;

        for (Lapangan lap : lapanganList) {
            boolean matchSearch = lap.getNama().toLowerCase(Locale.getDefault()).contains(q)
                    || lap.getAlamat().toLowerCase(Locale.getDefault()).contains(q);
            boolean matchCabang = cab.equals("Semua") || lap.getJenis().equalsIgnoreCase(cab);
            if (matchSearch && matchCabang) filteredList.add(lap);
        }
        adapter.notifyDataSetChanged();
    }

    private void showProfileMenu() {
        PopupMenu popupMenu = new PopupMenu(this, ivProfile);
        popupMenu.getMenuInflater().inflate(R.menu.profile_menu, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.menu_profile) {
                startActivity(new Intent(MainActivity.this, ProfileActivity.class));
                return true;
            } else if (id == R.id.menu_history) {
                startActivity(new Intent(MainActivity.this, HistoryActivity.class));
                return true;
            } else if (id == R.id.menu_logout) {

                SharedPreferences prefs = getSharedPreferences("USER_SESSION", MODE_PRIVATE);
                prefs.edit().clear().apply();

                Toast.makeText(this, "Logout berhasil!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
                return true;
            }
            return false;
        });
        popupMenu.show();
    }
}
