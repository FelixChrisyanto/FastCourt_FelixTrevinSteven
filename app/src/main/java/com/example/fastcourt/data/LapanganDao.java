package com.example.fastcourt.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface LapanganDao {

    // ✅ Tambahkan method insert dan ambil data
    @Insert
    void insertLapangan(LapanganEntity lapangan);

    @Query("SELECT * FROM lapangan")
    List<LapanganEntity> getAllLapangan();
}
