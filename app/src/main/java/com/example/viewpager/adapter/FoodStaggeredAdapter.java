package com.example.viewpager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.viewpager.R;

import java.util.List;

public class FoodStaggeredAdapter extends RecyclerView.Adapter<FoodStaggeredAdapter.SVHolder> {

    List<FoodModel> list;

    public FoodStaggeredAdapter(List<FoodModel> list) { this.list = list; }

    @NonNull
    @Override
    public SVHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_food_staggered, parent, false);
        return new SVHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull SVHolder h, int position) {
        FoodModel f = list.get(position);
        h.image.setImageResource(f.getImg());
        h.title.setText(f.getTitle());
    }

    @Override
    public int getItemCount() { return list.size(); }

    class SVHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title;

        public SVHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.imgFood);
            title = itemView.findViewById(R.id.txtFoodTitle);
        }
    }
}

