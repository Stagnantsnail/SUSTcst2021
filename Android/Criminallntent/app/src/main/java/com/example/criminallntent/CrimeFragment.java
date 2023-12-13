package com.example.criminallntent;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import java.util.UUID;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CrimeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CrimeFragment extends Fragment {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_CRIME_UUID = "crime_id";

    // TODO: Rename and change types of parameters

    private Crime mCrime;
    private EditText mTxtTitle;
    private Button mBtnDate;
    private CheckBox mChkSolved;

    public CrimeFragment() {
        mCrime = new Crime();
        // Required empty public constructor
    }


    public static CrimeFragment newInstance(UUID crimeId) {
        CrimeFragment fragment = new CrimeFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_CRIME_UUID, crimeId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        UUID id;
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            id =(UUID) getArguments().getSerializable(ARG_CRIME_UUID);
            mCrime = CrimeLab.get(getActivity()).getCrime(id);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_crime, container, false);
        mTxtTitle = v.findViewById(R.id.crime_title);
        mBtnDate = v.findViewById(R.id.crime_date);
        mChkSolved = v.findViewById(R.id.crime_solved);

        mCrime.setTitle("Text 1");
        mTxtTitle.setText(mCrime.getTitle());
        mBtnDate.setText(mCrime.getDate().toString());
        mChkSolved.setChecked(mCrime.isSolved());
        mChkSolved.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                mCrime.setSolved(isChecked);
            }
        });

        return v;
    }
}