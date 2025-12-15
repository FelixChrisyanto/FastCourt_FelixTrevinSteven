package com.example.fastcourt;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fastcourt.api.ApiClient;
import com.example.fastcourt.api.ApiService;
import com.example.fastcourt.api.UserResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword;
    private Button btnRegister, btnBackToLogin;
    private TextView tvErrorName, tvErrorEmail, tvErrorPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // 🔹 Inisialisasi komponen UI
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);
        btnBackToLogin = findViewById(R.id.btnBackToLogin);
        tvErrorName = findViewById(R.id.tvErrorName);
        tvErrorEmail = findViewById(R.id.tvErrorEmail);
        tvErrorPassword = findViewById(R.id.tvErrorPassword);

        // 🔹 Tombol Register
        btnRegister.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Reset error
            tvErrorName.setVisibility(View.GONE);
            tvErrorEmail.setVisibility(View.GONE);
            tvErrorPassword.setVisibility(View.GONE);

            boolean hasError = false;

            // Validasi input
            if (name.isEmpty()) {
                tvErrorName.setText("Harap isi nama terlebih dahulu");
                tvErrorName.setVisibility(View.VISIBLE);
                hasError = true;
            }
            if (email.isEmpty()) {
                tvErrorEmail.setText("Harap isi email terlebih dahulu");
                tvErrorEmail.setVisibility(View.VISIBLE);
                hasError = true;
            }
            if (password.isEmpty()) {
                tvErrorPassword.setText("Harap isi password terlebih dahulu");
                tvErrorPassword.setVisibility(View.VISIBLE);
                hasError = true;
            }
            if (hasError) return;

            // 🔸 Panggil API register.php
            ApiService apiService = ApiClient.getClient().create(ApiService.class);
            Call<UserResponse> call = apiService.registerUser(name, email, password);

            call.enqueue(new Callback<UserResponse>() {
                @Override
                public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        UserResponse userResponse = response.body();

                        if (userResponse.isSuccess()) {

                            // ============================
                            // 🔥 SIMPAN NAMA KE SESSION
                            // ============================
                            SharedPreferences prefs = getSharedPreferences("USER_SESSION", MODE_PRIVATE);
                            prefs.edit()
                                    .putString("nama", name)
                                    .apply();
                            // ============================

                            Toast.makeText(RegisterActivity.this, "Registrasi berhasil!", Toast.LENGTH_SHORT).show();

                            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                            finish();
                        } else {
                            Toast.makeText(RegisterActivity.this, userResponse.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(RegisterActivity.this, "Response tidak valid dari server", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<UserResponse> call, Throwable t) {
                    Toast.makeText(RegisterActivity.this,
                            "Gagal konek ke server: " + t.getMessage(),
                            Toast.LENGTH_LONG).show();
                }
            });
        });

        // 🔹 Tombol kembali ke Login
        btnBackToLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
