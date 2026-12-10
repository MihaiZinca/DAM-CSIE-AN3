package com.example.seminar11;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface UserDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Angajat> angajati);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insert(Angajat angajat);

    @Query("SELECT * FROM ANGAJATI")
    List<Angajat>getAll();

    @Query("SELECT * FROM ANGAJATI ORDER BY COD")
    List<Angajat>getCodSorted();

    @Query("SELECT * FROM ANGAJATI ORDER BY VARSTA DESC")
    List<Angajat>getAgeSorted();

    @Query("SELECT * FROM ANGAJATI WHERE VARSTA<:maxAGE ORDER BY VARSTA")
    List<Angajat>getAgeFilter(int maxAGE);

    @Query("DELETE FROM ANGAJATI")
    void deleteAll();

}
