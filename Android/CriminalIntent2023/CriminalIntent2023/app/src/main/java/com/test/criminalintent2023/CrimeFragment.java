package com.test.criminalintent2023;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import java.util.Date;
import java.util.UUID;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CrimeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CrimeFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_UUID = "arg_uuid";

    // TODO: Rename and change types of parameters
    private UUID mUUID;

    private Crime mCrime;
    private TextView mTvTitle;
    private CheckBox mChkSolved;
    private Button mBtnDate;
    private static final int REQUEST_DATE = 0;
    private CrimeViewModel mCrimeViewModel;
    public CrimeFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment CrimeFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static CrimeFragment newInstance(UUID uuid) {
        CrimeFragment fragment = new CrimeFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_UUID, uuid);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mUUID = (UUID) getArguments().getSerializable(ARG_UUID);
            //mCrime = CrimeLab.getInstance(getActivity()).getCrime(mUUID);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_crime, container, false);
        mTvTitle = v.findViewById(R.id.crime_title);
        mChkSolved = v.findViewById(R.id.crime_solved);
        mBtnDate = v.findViewById(R.id.crime_date);

        mCrimeViewModel = new ViewModelProvider(this).get(CrimeViewModel.class);
        mCrimeViewModel.getCrimeByUUID(mUUID).getValue();
        mCrimeViewModel.getCrimeByUUID(mUUID).observe(getActivity(),
                crime -> {mCrime = crime;
                 mTvTitle.setText(crime.getTitle().toString());
                 mBtnDate.setText(crime.getDate().toString());
                 mChkSolved.setChecked(crime.isSolved());
                 mTvTitle.addTextChangedListener(new TextWatcher() {
                     @Override
                     public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                     }
                     @Override
                     public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                     }
                     @Override
                     public void afterTextChanged(Editable editable) {
                         crime.setTitle(editable.toString());
                    }});
                    mChkSolved.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                            crime.setSolved(b);
                        }
                    });
        });

//        mTvTitle.setText(mCrime.getTitle().toString());
//        mBtnDate.setText(mCrime.getDate().toString());
//        mChkSolved.setChecked(mCrime.isSolved());
//
//        mTvTitle.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
////                mCrime.setTitle(charSequence.toString());
//            }
//
//            @Override
//            public void afterTextChanged(Editable editable) {
//                mCrime.setTitle(editable.toString());
//            }
//        });
//
//        mChkSolved.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//            @Override
//            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
//                mCrime.setSolved(b);
//            }
//        });
//        mBtnDate.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                FragmentManager fm = getParentFragmentManager();
////                DatePickerFragment dialog = new DatePickerFragment();
////                DatePickerFragment dialog =
////                        DatePickerFragment.newInstance(mCrime.getDate());
////                dialog.setTargetFragment(CrimeFragment.this, REQUEST_DATE);
////                dialog.show(fm, "crimeDate");
//            }
//        });
        //mCrimeViewModel.getCrimeByUUID(mUUID).setValue(mCrime);
        return v;
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (resultCode != Activity.RESULT_OK) {
            return;
        }
        if (requestCode == REQUEST_DATE) {
            Date date = (Date) data.getSerializableExtra(DatePickerFragment.EXTRA_DATE);
            //mCrime.setDate(date);
            //mBtnDate.setText(mCrime.getDate().toString());
        }
    }

    @Override
    public void onStop() {
        super.onStop();
        mCrimeViewModel.update(mCrime);
    }
}