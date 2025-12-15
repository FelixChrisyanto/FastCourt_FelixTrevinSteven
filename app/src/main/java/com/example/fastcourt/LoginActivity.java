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

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private TextView tvErrorEmail, tvErrorPassword;
    private Button btnLogin, btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        checkSession();

        btnLogin.setOnClickListener(v -> attemptLogin());
        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class))
        );
    }

    private void initViews() {
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        tvErrorEmail = findViewById(R.id.tvErrorEmail);
        tvErrorPassword = findViewById(R.id.tvErrorPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
    }

    private void checkSession() {
        SharedPreferences prefs = getSharedPreferences("USER_SESSION", MODE_PRIVATE);
        int savedId = prefs.getInt("id_user", -1);

        if (savedId != -1) {
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
        }
    }

    private void attemptLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        tvErrorEmail.setVisibility(View.GONE);
        tvErrorPassword.setVisibility(View.GONE);

        boolean valid = true;

        if (email.isEmpty()) {
            tvErrorEmail.setText("Email tidak boleh kosong");
            tvErrorEmail.setVisibility(View.VISIBLE);
            valid = false;
        }

        if (password.isEmpty()) {
            tvErrorPassword.setText("Password tidak boleh kosong");
            tvErrorPassword.setVisibility(View.VISIBLE);
            valid = false;
        }

        if (!valid) return;

        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<UserResponse> call = apiService.loginUser(email, password);

        call.enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(LoginActivity.this, "Response tidak valid dari server", Toast.LENGTH_SHORT).show();
                    return;
                }

                UserResponse userResponse = response.body();

                if (!userResponse.isSuccess()) {
                    Toast.makeText(LoginActivity.this, userResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    return;
                }

                // Simpan session
                SharedPreferences.Editor editor = getSharedPreferences("USER_SESSION", MODE_PRIVATE).edit();
                editor.putInt("id_user", userResponse.getIdUser());
                editor.putString("nama", userResponse.getNama());
                editor.putString("email", userResponse.getEmail());
                editor.apply();

                Toast.makeText(LoginActivity.this, "Login berhasil!", Toast.LENGTH_SHORT).show();

                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            }

            @Override
            public void onFailure(Call<UserResponse> call, Throwable t) {
                Toast.makeText(LoginActivity.this, "Gagal konek ke server: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
