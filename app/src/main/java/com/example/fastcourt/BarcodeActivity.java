package com.example.fastcourt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;

public class BarcodeActivity extends AppCompatActivity {

    private ImageView imgQr;
    private TextView tvKode;
    private Button btnBackDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_barcode);

        imgQr = findViewById(R.id.imgQr);
        tvKode = findViewById(R.id.tvKode);
        btnBackDashboard = findViewById(R.id.btnBackDashboard);

        // Ambil kode booking dari intent
        String kode = getIntent().getStringExtra("kode_booking");
        tvKode.setText("Kode Booking: " + kode);

        generateQR(kode);

        // Tombol kembali ke dashboard
        btnBackDashboard.setOnClickListener(v -> {
            Intent intent = new Intent(BarcodeActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void generateQR(String text) {
        try {
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            imgQr.setImageBitmap(
                    barcodeEncoder.encodeBitmap(text, BarcodeFormat.QR_CODE, 800, 800)
            );
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }
}
