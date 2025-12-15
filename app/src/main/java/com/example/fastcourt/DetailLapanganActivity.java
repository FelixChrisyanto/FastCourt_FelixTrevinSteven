package com.example.fastcourt;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class DetailLapanganActivity extends AppCompatActivity {

    private ImageView imgLapanganDetail;
    private TextView tvNamaDetail, tvLokasiDetail, tvHargaDetail, tvFasilitasDetail, tvJamBukaDetail;
    private Button btnPesan, btnKirimRating;

    private int idLapangan;
    private int hargaWeekdayInt;
    private int hargaWeekendInt;
    private String gambarUrl;
    private String namaLapangan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_lapangan);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Detail Lapangan");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // init views
        imgLapanganDetail = findViewById(R.id.imgLapanganDetail);
        tvNamaDetail = findViewById(R.id.tvNamaDetail);
        tvLokasiDetail = findViewById(R.id.tvLokasiDetail);
        tvHargaDetail = findViewById(R.id.tvHargaDetail);
        tvFasilitasDetail = findViewById(R.id.tvFasilitasDetail);
        tvJamBukaDetail = findViewById(R.id.tvJamBukaDetail);
        btnPesan = findViewById(R.id.btnPesan);
        btnKirimRating = findViewById(R.id.btnKirimRating);   // <── tombol rating

        // Ambil data dari Intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {

            idLapangan = extras.getInt("id_lapangan", -1);
            hargaWeekdayInt = extras.getInt("harga_weekday", 0);
            hargaWeekendInt = extras.getInt("harga_weekend", 0);

            gambarUrl = extras.getString("gambar", "");
            namaLapangan = extras.getString("nama", "");

            tvNamaDetail.setText(namaLapangan);

            String lokasi = extras.getString("lokasi", "-");
            tvLokasiDetail.setText(lokasi);

            tvFasilitasDetail.setText(extras.getString("fasilitas", "-"));
            tvJamBukaDetail.setText("Jam buka: " + extras.getString("jamBuka", "-"));

            tvHargaDetail.setText(
                    "Weekday: Rp " + hargaWeekdayInt +
                            "\nWeekend: Rp " + hargaWeekendInt
            );

            Glide.with(this)
                    .load(gambarUrl)
                    .placeholder(R.drawable.placeholder_image)
                    .error(R.drawable.error_image)
                    .into(imgLapanganDetail);
        }

        // klik lokasi untuk buka Google Maps
        tvLokasiDetail.setOnClickListener(v -> {
            String lokasiText = tvLokasiDetail.getText().toString();
            if (lokasiText == null || lokasiText.trim().isEmpty() || lokasiText.equals("-")) {
                Toast.makeText(this, "Lokasi tidak tersedia", Toast.LENGTH_SHORT).show();
            } else {
                openLocationInMaps(lokasiText);
            }
        });

        // tombol pesan
        btnPesan.setOnClickListener(v -> {
            Intent intent = new Intent(DetailLapanganActivity.this, FormReservasiActivity.class);
            intent.putExtra("id_lapangan", idLapangan);
            intent.putExtra("harga_weekday", hargaWeekdayInt);
            intent.putExtra("harga_weekend", hargaWeekendInt);
            intent.putExtra("nama_lapangan", namaLapangan);
            intent.putExtra("gambar", gambarUrl);
            startActivity(intent);
        });

        // tombol kirim rating
        btnKirimRating.setOnClickListener(v -> {
            Intent intent = new Intent(DetailLapanganActivity.this, RatingActivity.class);
            intent.putExtra("id_lapangan", idLapangan);
            startActivity(intent);
        });
    }

    private void openLocationInMaps(String lokasi) {
        try {
            String uri = "geo:0,0?q=" + Uri.encode(lokasi);
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
            intent.setPackage("com.google.android.apps.maps");
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            try {
                String url = "https://www.google.com/maps/search/?api=1&query=" + Uri.encode(lokasi);
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(browserIntent);
            } catch (Exception ex) {
                Toast.makeText(this, "Tidak dapat membuka Maps", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
