package com.test.criminalintent2023;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.UUID;

public class CrimeViewModel extends AndroidViewModel {
    private CrimeRepository mRepository;
    private final LiveData<List<Crime>> mAllCrimes;

    public CrimeViewModel(@NonNull Application application) {
        super(application);
        mRepository = new CrimeRepository(application);
        mAllCrimes = mRepository.getAllCrimes();
    }
    public LiveData<List<Crime>> getAllCrimes() { return mAllCrimes; }
    public LiveData<Crime> getCrimeById(int id) {return mRepository.getCrimeById(id);}
    public LiveData<Crime> getCrimeByUUID(UUID uuid) {return mRepository.getCrimeByUUID(uuid);}
    public void insert(Crime crime) { mRepository.insert(crime); }
    public void update(Crime crime) { mRepository.update(crime); }
    public void delete(Crime crime) { mRepository.delete(crime); }

}
