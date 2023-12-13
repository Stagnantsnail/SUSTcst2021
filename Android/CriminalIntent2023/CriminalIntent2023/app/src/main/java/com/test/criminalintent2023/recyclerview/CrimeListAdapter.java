package com.test.criminalintent2023.recyclerview;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;

import com.test.criminalintent2023.Crime;


public class CrimeListAdapter extends ListAdapter<Crime, CrimeViewHolder> {

    public CrimeListAdapter(@NonNull DiffUtil.ItemCallback<Crime> diffCallback) {
        super(diffCallback);
    }

    @Override
    public CrimeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        return new CrimeViewHolder(inflater, parent);
    }

    @Override
    public void onBindViewHolder(@NonNull CrimeViewHolder holder, int position) {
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
}