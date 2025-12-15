package com.example.fastcourt;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class RatingActivity extends AppCompatActivity {

    private RatingBar ratingBar;
    private EditText etKomentar;
    private Button btnKirim;
    private int idLapangan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rating);

        ratingBar = findViewById(R.id.ratingBar);
        etKomentar = findViewById(R.id.etKomentar);
        btnKirim = findViewById(R.id.btnKirim);

        // ambil id lapangan dari intent
        idLapangan = getIntent().getIntExtra("id_lapangan", -1);

        btnKirim.setOnClickListener(v -> kirimRating());
    }

    private void kirimRating() {
        float nilaiRating = ratingBar.getRating();
        String komentar = etKomentar.getText().toString();

        // Ambil session user yang benar dari USER_SESSION
        SharedPreferences pref = getSharedPreferences("USER_SESSION", MODE_PRIVATE);
        int idUser = pref.getInt("id_user", -1);

        if (idUser == -1) {
            Toast.makeText(this, "User tidak ditemukan", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = "http://10.0.2.2/fastcourt_api/add_rating.php";

        StringRequest request = new StringRequest(
                Request.Method.POST,
                url,
                response -> {
                    Toast.makeText(this, "Rating berhasil dikirim", Toast.LENGTH_SHORT).show();
                    finish();
                },
                error -> Toast.makeText(this, "Gagal: " + error.getMessage(),
                        Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id_user", String.valueOf(idUser));
                params.put("id_lapangan", String.valueOf(idLapangan));
                params.put("nilai_rating", String.valueOf(nilaiRating));
                params.put("komentar", komentar);
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}
