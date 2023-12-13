package com.test.criminalintent2023.recyclerview;


import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.test.criminalintent2023.Crime;
import com.test.criminalintent2023.CrimeActivity;
import com.test.criminalintent2023.CrimePagerActivity;
import com.test.criminalintent2023.R;


class CrimeViewHolder extends RecyclerView.ViewHolder {
    private SwipeRevealLayout swipeLayout;
    private View frontLayout;
    private View deleteLayout;

    private TextView mTitle;
    private TextView mDate;
    private Crime mCrime;
    public CrimeViewHolder(LayoutInflater inflater, ViewGroup parent) {
        super(inflater.inflate(R.layout.list_item_crime2, parent, false));
        mTitle = itemView.findViewById(R.id.list_item_crime_title);
        mDate = itemView.findViewById(R.id.list_item_crime_date);
        swipeLayout = (SwipeRevealLayout) itemView.findViewById(R.id.swipe_layout);
        frontLayout = itemView.findViewById(R.id.front_layout);
        deleteLayout = itemView.findViewById(R.id.delete_layout);

        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                //todo 启动CrimeActivity并传递当前的crime
                Intent intent = CrimeActivity.newIntent(itemView.getContext(), mCrime.getId());
                itemView.getContext().startActivity(intent);
            }
        });
    }
    public void bind(Crime crime) {
        mCrime = crime;
        mTitle.setText(mCrime.getTitle());
        mDate.setText(mCrime.getDate().toString());
        deleteLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //todo
//                mCrimeAdapter.mCrimes.remove(getAdapterPosition());
//                mCrimeAdapter.notifyItemRemoved(getAdapterPosition());
            }
        });
        frontLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = CrimeActivity.newIntent(itemView.getContext(), mCrime.getId());
                itemView.getContext().startActivity(intent);
            }
        });
    }

}