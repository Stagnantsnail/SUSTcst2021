package com.test.criminalintent2023;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CrimePagerActivity extends AppCompatActivity {
    private static final String EX_UUID = "ex_uuid";
    public static final String RES_POS = "res_pos";
    private ViewPager2 mViewPager;
    private List<Crime> mCrimes;
    private ArrayList<Integer> mChangedPos;

    public static Intent newIntent(Context context, UUID uuid) {
        Intent intent = new Intent(context, CrimePagerActivity.class);
        intent.putExtra(EX_UUID, uuid);
        return intent;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crime_pager);
        UUID uuid = (UUID) getIntent().getSerializableExtra(EX_UUID);
        mChangedPos = new ArrayList<Integer>();
        mCrimes = CrimeLab.getInstance(this).getCrimes();
        mViewPager = findViewById(R.id.crime_pager);

//        FragmentManager fragmentManager = getSupportFragmentManager();
        mViewPager.setAdapter(new FragmentStateAdapter(this) {
            @Override
            public int getItemCount() {
                return mCrimes.size();
            }

            @NonNull
            @Override
            public Fragment createFragment(int position) {
                Crime crime = mCrimes.get(position);
                mChangedPos.add(position);
                return CrimeFragment.newInstance(crime.getId());

            }
        });
        for (int i = 0; i < mCrimes.size(); i++) {
            if (mCrimes.get(i).getId().equals(uuid)) {
                mViewPager.setCurrentItem(i);
                break;
            }
        }
        Intent intent = new Intent();
        intent.putIntegerArrayListExtra(RES_POS, mChangedPos);
        setResult(RESULT_OK, intent);
    }
}