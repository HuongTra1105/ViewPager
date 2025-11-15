package com.example.viewpager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.viewpager.R;

import org.jspecify.annotations.NonNull;

import java.util.List;

public class FoodGridAdapter extends RecyclerView.Adapter<FoodGridAdapter.GridVH> {

    List<FoodModel> list;

    public FoodGridAdapter(List<FoodModel> list) { this.list = list; }

    @NonNull
    @Override
    public GridVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_food_grid, parent, false);
        return new GridVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull GridVH h, int position) {
        FoodModel f = list.get(position);
        h.image.setImageResource(f.getImg());
        h.title.setText(f.getTitle());
    }

    @Override
    public int getItemCount() { return list.size(); }

    class GridVH extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title;

        public GridVH(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.imgFood);
            title = itemView.findViewById(R.id.txtFoodTitle);
        }
    }
}
