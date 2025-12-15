package com.example.fastcourt.data;

import androidx.room.Database;
import androidx.room.RoomDatabase;

// ✅ Daftar semua Entity yang digunakan Room
@Database(
        entities = {
                LapanganEntity.class,
                UserEntity.class
        },
        version = 2, // ⬅️ Versi database terbaru (naikkan setiap kali ubah struktur tabel)
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    // ✅ DAO untuk tabel Lapangan
    public abstract LapanganDao lapanganDao();

    // ✅ DAO untuk tabel User (register/login)
    public abstract UserDao userDao();
}
