package com.example.fastcourt;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class FormReservasiActivity extends AppCompatActivity {

    private EditText etNamaPemesan, etTanggal, etJamMulai, etJamSelesai;
    private Button btnSimpanReservasi;

    private int idLapangan;
    private int hargaWeekday, hargaWeekend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_reservasi);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Form Reservasi Lapangan");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 🔥 Ambil data dari intent
        idLapangan = getIntent().getIntExtra("id_lapangan", -1);
        hargaWeekday = getIntent().getIntExtra("harga_weekday", 0);
        hargaWeekend = getIntent().getIntExtra("harga_weekend", 0);

        Log.d("FORM_RESERVASI", "ID LAPANGAN = " + idLapangan);

        if (idLapangan == -1) {
            Toast.makeText(this, "Lapangan tidak valid!", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Init view
        etNamaPemesan = findViewById(R.id.etNamaPemesan);
        etTanggal = findViewById(R.id.etTanggal);
        etJamMulai = findViewById(R.id.etJamMulai);
        etJamSelesai = findViewById(R.id.etJamSelesai);
        btnSimpanReservasi = findViewById(R.id.btnSimpanReservasi);

        etTanggal.setOnClickListener(v -> showDatePicker());
        etJamMulai.setOnClickListener(v -> showTimePicker(etJamMulai));
        etJamSelesai.setOnClickListener(v -> showTimePicker(etJamSelesai));

        btnSimpanReservasi.setOnClickListener(v -> validasiDanLanjutPembayaran());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, day) -> {
                    month++;
                    String tanggal = String.format("%04d-%02d-%02d", year, month, day);
                    etTanggal.setText(tanggal);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        dialog.show();
    }

    private void showTimePicker(EditText target) {
        Calendar calendar = Calendar.getInstance();

        TimePickerDialog dialog = new TimePickerDialog(
                this,
                (view, hour, minute) -> {
                    String time = String.format("%02d:%02d", hour, minute);
                    target.setText(time);
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
        );

        dialog.show();
    }

    private void validasiDanLanjutPembayaran() {

        String nama = etNamaPemesan.getText().toString().trim();
        String tanggal = etTanggal.getText().toString().trim();
        String jamMulai = etJamMulai.getText().toString().trim();
        String jamSelesai = etJamSelesai.getText().toString().trim();

        if (nama.isEmpty() || tanggal.isEmpty() || jamMulai.isEmpty() || jamSelesai.isEmpty()) {
            Toast.makeText(this, "Semua data wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        int durasi = hitungDurasi(jamMulai, jamSelesai);
        if (durasi <= 0) {
            Toast.makeText(this, "Jam selesai harus lebih besar dari jam mulai!", Toast.LENGTH_SHORT).show();
            return;
        }

        int totalHarga = hitungTotalHarga(tanggal, hargaWeekday, hargaWeekend, durasi);

        // 🔥 Ambil ID user dari SharedPreferences
        SharedPreferences prefs = getSharedPreferences("USER_SESSION", MODE_PRIVATE);
        int idUser = prefs.getInt("id_user", -1);

        Log.d("FORM_RESERVASI", "ID USER DARI SESSION = " + idUser);

        if (idUser == -1) {
            Toast.makeText(this, "User tidak ditemukan, silakan login ulang!", Toast.LENGTH_SHORT).show();
            return;
        }

        // 🔥 Kirim ke PaymentActivity
        Intent i = new Intent(this, PaymentActivity.class);
        i.putExtra("id_user", idUser);
        i.putExtra("id_lapangan", idLapangan);
        i.putExtra("nama", nama);
        i.putExtra("tanggal", tanggal);
        i.putExtra("jamMulai", jamMulai);
        i.putExtra("jamSelesai", jamSelesai);
        i.putExtra("durasi", durasi);
        i.putExtra("totalHarga", totalHarga);

        startActivity(i);
    }

    private int hitungDurasi(String mulai, String selesai) {
        try {
            int h1 = Integer.parseInt(mulai.split(":")[0]);
            int h2 = Integer.parseInt(selesai.split(":")[0]);
            return h2 - h1;
        } catch (Exception e) {
            return -1;
        }
    }

    public int hitungTotalHarga(String tanggal, int hargaWeekday, int hargaWeekend, int durasiJam) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date date = sdf.parse(tanggal);
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);

            int day = cal.get(Calendar.DAY_OF_WEEK);
            boolean isWeekend = (day == Calendar.SATURDAY || day == Calendar.SUNDAY);

            return (isWeekend ? hargaWeekend : hargaWeekday) * durasiJam;

        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
