package com.cybexo.socialapp.adapter.search;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.utils.Utils;
import com.google.gson.Gson;

import java.util.ArrayList;

import static android.content.Context.MODE_PRIVATE;

public class SearchSavingAdapter extends RecyclerView.Adapter<SearchSavingAdapter.MyViewHolder> {

    ArrayList<String> dataList;
    public FragmentActivity mActivity;
    private AdapterCallback mAdapterCallback;

    public SearchSavingAdapter(ArrayList<String> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        try {
            this.mAdapterCallback = ((AdapterCallback) mActivity);
        } catch (ClassCastException e) {
            throw new ClassCastException("Activity must implement AdapterCallback.");
        }
    }


    @NonNull
    @Override
    public SearchSavingAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.search_save_history_view, parent, false);
        return new SearchSavingAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SearchSavingAdapter.MyViewHolder holder, int position) {
        holder.searchHistory.setText(dataList.get(position));
        String s = dataList.get(position);

        holder.searchHistory.setOnClickListener(view -> {
            Utils.showLoger("searchHistory Button " + s);
               mAdapterCallback.onMethodCallback(s);
            if (!dataList.contains(s))
            {
                dataList.add(s);
            }

        });


        holder.removeBtn.setOnClickListener(view -> {

            dataList.remove(holder.getAdapterPosition());
            SharedPreferences sharedPreferences = mActivity.getSharedPreferences("shared preferences", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            Gson gson = new Gson();
            String json = gson.toJson(dataList);
            editor.putString("search_list", json);
            editor.apply();
            editor.commit();
            Utils.showToast(mActivity, "Remove Items");
            notifyDataSetChanged();

        });

    }

    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView searchHistory;
        ImageButton removeBtn;

        MyViewHolder(View view) {
            super(view);
            this.searchHistory = view.findViewById(R.id.searchHistory);
            this.removeBtn = view.findViewById(R.id.removeBtn);

        }
    }

    public interface AdapterCallback {
        void onMethodCallback(String s);
    }
}
