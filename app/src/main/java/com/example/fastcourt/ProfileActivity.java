package com.example.fastcourt;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvNama, tvEmail;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // ==== Setup Action Bar ====
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Profil Pengguna");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // ==== Inisialisasi View ====
        tvNama = findViewById(R.id.tvNamaUser);
        tvEmail = findViewById(R.id.tvEmailUser);
        btnLogout = findViewById(R.id.btnLogoutProfile);

        // ==== Ambil data user dari SharedPreferences ====
        SharedPreferences userSession = getSharedPreferences("USER_SESSION", MODE_PRIVATE);
        String email = userSession.getString("email", "email@contoh.com");
        String nama = userSession.getString("username", "Pengguna");

        // ==== Tampilkan ke UI ====
        tvNama.setText(nama);
        tvEmail.setText(email);

        // ==== Tombol Logout ====
        btnLogout.setOnClickListener(v -> {
            userSession.edit().clear().apply(); // hapus session

            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
