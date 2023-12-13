package com.test.criminalintent2023;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import java.util.UUID;

public class CrimeActivity extends AppCompatActivity {
    private static final String EX_UUID = "ex_uuid";

    public static Intent newIntent(Context context, UUID uuid) {
        Intent intent = new Intent(context, CrimeActivity.class);
        intent.putExtra(EX_UUID, uuid);
        return intent;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        UUID uuid = (UUID) getIntent().getSerializableExtra(EX_UUID);

        FragmentManager fm = getSupportFragmentManager();
        Fragment fragment =
                fm.findFragmentById(R.id.fragment_container);
        Intent intent = getIntent();

        if (fragment == null) {
            fragment = CrimeFragment.newInstance(uuid);
            fm.beginTransaction()
                    .add(R.id.fragment_container, fragment)
                    .commit();
        }

    }
}