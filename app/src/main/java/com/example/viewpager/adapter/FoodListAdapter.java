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

public class FoodListAdapter extends RecyclerView.Adapter<FoodListAdapter.FoodViewHolder> {

    List<FoodModel> list;

    public FoodListAdapter(List<FoodModel> list) { this.list = list; }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_food_list, parent, false);
        return new FoodViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {
        FoodModel food = list.get(position);
        holder.img.setImageResource(food.getImg());
        holder.title.setText(food.getTitle());
        holder.desc.setText(food.getDesc());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class FoodViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView title, desc;

        public FoodViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgFood);
            title = itemView.findViewById(R.id.txtFoodTitle);
            desc = itemView.findViewById(R.id.txtFoodDesc);
        }
    }
}
