package com.test.criminalintent2023;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.UUID;

class CrimeRepository {

    private CrimeDao mCrimeDao;
    //private LiveData<List<Crime>> mAllCrimes;

    // Note that in order to unit test the WordRepository, you have to remove the Application
    // dependency. This adds complexity and much more code, and this sample is not about testing.
    // See the BasicSample in the android-architecture-components repository at
    // https://github.com/googlesamples
    CrimeRepository(Application application) {
        CrimeRoomDatabase db = CrimeRoomDatabase.getDatabase(application);
        mCrimeDao = db.crimeDao();
        //mAllCrimes = mCrimeDao.getAllCrimes();
    }

    // Room executes all queries on a separate thread.
    // Observed LiveData will notify the observer when the data has changed.
    LiveData<List<Crime>> getAllCrimes() {
        return mCrimeDao.getAllCrimes();
    }
    LiveData<Crime> getCrimeById(int rowid) { return mCrimeDao.getCrimeById(rowid);}
    LiveData<Crime> getCrimeByUUID(UUID uuid) { return mCrimeDao.getCrimeByUUID(uuid);}

    // You must call this on a non-UI thread or your app will throw an exception. Room ensures
    // that you're not doing any long running operations on the main thread, blocking the UI.
    void insert(Crime crime) {
        CrimeRoomDatabase.databaseWriteExecutor.execute(() -> {
            mCrimeDao.insert(crime);
        });
    }

    void update(Crime crime) {
        CrimeRoomDatabase.databaseWriteExecutor.execute(() -> {
            mCrimeDao.update(crime);
        });
    }

    void delete(Crime crime) {
        CrimeRoomDatabase.databaseWriteExecutor.execute(() -> {
            mCrimeDao.delete(crime);
        });
    }
}
