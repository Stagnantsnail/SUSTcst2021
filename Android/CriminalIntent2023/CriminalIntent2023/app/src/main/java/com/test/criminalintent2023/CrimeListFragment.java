package com.test.criminalintent2023;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.chauthai.swipereveallayout.ViewBinderHelper;
import com.test.criminalintent2023.recyclerview.CrimeListAdapter;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CrimeListFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CrimeListFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private static final int REQ_ITEM = 0;

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    private RecyclerView mCrimeRecyclerView;
    private CrimeListAdapter mCrimeAdapter;
    //private int mChangedPos = -1;

    private CrimeViewModel mCrimeViewModel;

    public CrimeListFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment CrimeListFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static CrimeListFragment newInstance(String param1, String param2) {
        CrimeListFragment fragment = new CrimeListFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
//    public View onCreateView(LayoutInflater inflater, ViewGroup container,
//                             Bundle savedInstanceState) {
//        // Inflate the layout for this fragment
//        View v = inflater.inflate(R.layout.fragment_crime_list, container, false);
//        mCrimeRecyclerView = v.findViewById(R.id.crime_recycler_view);
//        mCrimeRecyclerView.setLayoutManager(
//                new LinearLayoutManager(getActivity()));
//
//        CrimeLab crimeLab = CrimeLab.getInstance(getActivity());
//        List<Crime> crimes = crimeLab.getCrimes();
//        mCrimeAdapter = new CrimeAdapter(crimes);
//        mCrimeRecyclerView.setAdapter(mCrimeAdapter);
//
//        return v;
//    }
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_crime_list, container, false);
        mCrimeRecyclerView = v.findViewById(R.id.crime_recycler_view);
        mCrimeRecyclerView.setLayoutManager(
                new LinearLayoutManager(getActivity()));
//        CrimeLab crimeLab = CrimeLab.getInstance(getActivity());
//        List<Crime> crimes = crimeLab.getCrimes();
//        mCrimeAdapter = new CrimeAdapter(crimes);
//        mCrimeRecyclerView.setAdapter(mCrimeAdapter);
        final CrimeListAdapter adapter
                = new CrimeListAdapter(new CrimeListAdapter.CrimeDiff());
        mCrimeRecyclerView.setAdapter(adapter);
        // Create the observer which updates the UI.
//        final Observer<Crime> nameObserver = new Observer<Crime>() {
//            @Override
//            public void onChanged(Crime crime) {
//                mCrimeAdapter.setCrimes();
//
//            }
//        };
        mCrimeViewModel = new ViewModelProvider(this).get(CrimeViewModel.class);
//        mCrimeViewModel.getAllCrimes().observe(getActivity(),
//                crimelist -> {mCrimeAdapter.setCrimes(crimelist);
//                    mCrimeAdapter.notifyDataSetChanged();});
        mCrimeViewModel.getAllCrimes().observe(getActivity(),
                crimelist -> {adapter.submitList(crimelist);
                    //adapter.notifyDataSetChanged();
        });
        return v;
    }

/*    private class CrimeHolder extends RecyclerView.ViewHolder {
        private SwipeRevealLayout swipeLayout;
        private View frontLayout;
        private View deleteLayout;

        private TextView mTitle;
        private TextView mDate;
        private Crime mCrime;

        public CrimeHolder(LayoutInflater inflater, ViewGroup parent) {
            super(inflater.inflate(R.layout.list_item_crime2, parent, false));

            swipeLayout = (SwipeRevealLayout) itemView.findViewById(R.id.swipe_layout);
            frontLayout = itemView.findViewById(R.id.front_layout);
            deleteLayout = itemView.findViewById(R.id.delete_layout);

            mTitle = itemView.findViewById(R.id.list_item_crime_title);
            mDate = itemView.findViewById(R.id.list_item_crime_date);

//                itemView.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
////                    Toast.makeText(getActivity(),
////                            mCrime.getTitle() + " clicked",
////                            Toast.LENGTH_SHORT).show();
////                    Intent intent = CrimeActivity.newIntent(getActivity(),mCrime.getId());
//                        Intent intent = CrimePagerActivity.newIntent(getActivity(), mCrime.getId());
//                        mChangedPos = getAdapterPosition();
////                    startActivity(intent);
//
////                    startActivityForResult(intent, REQ_ITEM);
//                    }
//                });
        }

        public void bind(Crime crime) {
            mCrime = crime;
            mTitle.setText(mCrime.getTitle());
            mDate.setText(mCrime.getDate().toString());

            deleteLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    mCrimeAdapter.mCrimes.remove(getAdapterPosition());
                    mCrimeAdapter.notifyItemRemoved(getAdapterPosition());
                }
            });
            frontLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = CrimePagerActivity.newIntent(getActivity(), mCrime.getId());
                    startActivity(intent);
                }
            });
        }

    }*/

//    private class CrimeAdapter extends
//            RecyclerView.Adapter<CrimeHolder> {
//        public List<Crime> mCrimes;
//
//        private final ViewBinderHelper binderHelper = new ViewBinderHelper();
//
//        public CrimeAdapter(List<Crime> crimes) {
//            mCrimes = crimes;
//        }
//        public void setCrimes(List<Crime> crimes) {
//            mCrimes = crimes;
//        }
//
//        @NonNull
//        @Override
//        public CrimeHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//            LayoutInflater inflater = LayoutInflater.from(getActivity());
//            return new CrimeHolder(inflater, parent);
//        }
//
//        @Override
//        public void onBindViewHolder(@NonNull CrimeHolder holder, int position) {
//            Crime crime = mCrimes.get(position);
//
//            // Use ViewBindHelper to restore and save the open/close state of the SwipeRevealView
//            // put an unique string id as value, can be any string which uniquely define the data
//            binderHelper.bind(holder.swipeLayout, crime.getId().toString());
//
//            holder.bind(crime);
//        }
//
//        @Override
//        public int getItemCount() {
//            return mCrimes.size();
//        }
//
//    }

//    @Override
//    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
//        if (resultCode != Activity.RESULT_OK) {
//            return;
//        }
//        if (requestCode == REQ_ITEM) {
//            ArrayList<Integer> changedPosArr = data.getIntegerArrayListExtra(CrimePagerActivity.RES_POS);
//            for (Integer pos : changedPosArr) {
//                mCrimeAdapter.notifyItemChanged(pos);
//            }
//        }
//    }
    /*
    private class CrimeAdapter extends ListAdapter<Crime, CrimeHolder> {

    protected CrimeAdapter(@NonNull DiffUtil.ItemCallback<Crime> diffCallback) {
        super(diffCallback);
    }

    @NonNull
    @Override
    public CrimeHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        return new CrimeHolder(inflater, parent);
    }

    @Override
    public void onBindViewHolder(@NonNull CrimeHolder holder, int position) {
        Crime crime = getItem(position);
        holder.bind(crime);
        Log.d("MyTest", "Bind Pos: " + String.valueOf(position));
    }
    public static class CrimeDiff extends DiffUtil.ItemCallback<Crime> {

        @Override
        public boolean areItemsTheSame(@NonNull Crime oldItem, @NonNull Crime newItem) {
            return oldItem.getRowid() == newItem.getRowid();
        }

        @Override
        public boolean areContentsTheSame(@NonNull Crime oldItem, @NonNull Crime newItem) {
            return oldItem.getId().equals(newItem.getId());
        }
    }
}*/
//    @Override
    public void onResume() {
        super.onResume();
        //mCrimeAdapter.notifyDataSetChanged();
    }

}