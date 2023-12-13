package com.test.criminalintent2023;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Crime.class}, version = 2, exportSchema = false)
@TypeConverters({Converters.class})
public abstract class CrimeRoomDatabase extends RoomDatabase {
    public abstract CrimeDao crimeDao();
    private static volatile CrimeRoomDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 2;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static CrimeRoomDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (CrimeRoomDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    CrimeRoomDatabase.class, "crime_database")
                            .addCallback(sDatabaseCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
    private static RoomDatabase.Callback sDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);

            // If you want to keep data through app restarts,
            // comment out the following block
            databaseWriteExecutor.execute(() -> {
                // Populate the database in the background.
                // If you want to start with more items, just add them.
                CrimeDao dao = INSTANCE.crimeDao();
                dao.deleteAll();
                for (int i = 0; i < 10; i++) {
                    Crime crime = new Crime();
                    crime.setTitle("crime # " + i);
                    crime.setSolved(i % 2 == 0);
                    dao.insert(crime);
                }
            });
        }
    };

}

