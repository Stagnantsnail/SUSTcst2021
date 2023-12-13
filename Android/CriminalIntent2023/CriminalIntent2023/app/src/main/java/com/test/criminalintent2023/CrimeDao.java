package com.test.criminalintent2023;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
import java.util.UUID;

@Dao
public interface CrimeDao {
    @Query("SELECT * FROM tbl_crime")
    LiveData<List<Crime>> getAllCrimes();

    @Query("SELECT * FROM tbl_crime WHERE rowid = :rowid")
    LiveData<Crime> getCrimeById(int rowid);
    @Query("SELECT * FROM tbl_crime WHERE uuid = :uuid")
    LiveData<Crime> getCrimeByUUID(UUID uuid);

    @Insert
    void insert(Crime crime);

    @Delete
    void delete(Crime crime);

    @Update
    void update(Crime crime);

    @Query("DELETE FROM tbl_crime")
    void deleteAll();
}
