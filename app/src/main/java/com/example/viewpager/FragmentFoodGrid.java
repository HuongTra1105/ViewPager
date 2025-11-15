package com.example.viewpager;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.viewpager.adapter.FoodGridAdapter;
import com.example.viewpager.adapter.FoodModel;

import java.util.ArrayList;
import java.util.List;

public class FragmentFoodGrid extends Fragment {

    RecyclerView recyclerView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_food_grid, container, false);

        recyclerView = view.findViewById(R.id.recyclerFoodGrid);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        List<FoodModel> foods = new ArrayList<>();
        foods.add(new FoodModel(R.drawable.food1, "Bánh mì", ""));
        foods.add(new FoodModel(R.drawable.food2, "Gỏi cuốn", ""));
        foods.add(new FoodModel(R.drawable.food3, "Bún bò Huế", ""));
        foods.add(new FoodModel(R.drawable.food4, "Mì Quảng", ""));
        foods.add(new FoodModel(R.drawable.food5, "Bánh canh", ""));
        foods.add(new FoodModel(R.drawable.food6, "Cơm tấm", ""));

        recyclerView.setAdapter(new FoodGridAdapter(foods));
        return view;
    }
}
