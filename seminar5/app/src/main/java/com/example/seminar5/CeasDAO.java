package com.example.seminar5;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CeasDAO {

    @Insert
    long insertCeas(Ceas ceas);

    @Query("SELECT * FROM ceasuri")
    List<Ceas> getAll();

    @Query("SELECT * FROM ceasuri WHERE marca LIKE '%' || :marca || '%'")
    List<Ceas> getByMarca(String marca);

    @Query("SELECT * FROM ceasuri WHERE pret > :pretMin")
    List<Ceas> getScumpe(float pretMin);

    @Query("SELECT COUNT(*) FROM ceasuri")
    int count();

    @Update
    void updateCeas(Ceas ceas);

    @Delete
    void deleteCeas(Ceas ceas);

    @Query("DELETE FROM ceasuri")
    void deleteAll();
}