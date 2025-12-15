package com.example.fastcourt.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
public interface UserDao {

    @Insert
    long insertUser(UserEntity user); // mengembalikan id row

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    UserEntity getByEmail(String email);

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    UserEntity getUserByEmail(String email);


    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    UserEntity getByEmailAndPassword(String email, String password);
}

