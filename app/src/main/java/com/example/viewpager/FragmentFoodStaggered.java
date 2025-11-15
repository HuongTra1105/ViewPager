package com.example.viewpager;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.viewpager.adapter.FoodModel;
import com.example.viewpager.adapter.FoodStaggeredAdapter;

import java.util.ArrayList;
import java.util.List;

public class FragmentFoodStaggered extends Fragment {

    RecyclerView recyclerView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_food_staggered, container, false);

        recyclerView = view.findViewById(R.id.recyclerFoodStaggered);

        StaggeredGridLayoutManager layoutManager =
                new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);

        layoutManager.setGapStrategy(StaggeredGridLayoutManager.GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS);

        recyclerView.setLayoutManager(layoutManager);

        List<FoodModel> foods = new ArrayList<>();
        foods.add(new FoodModel(R.drawable.food1, "Bánh mì", ""));
        foods.add(new FoodModel(R.drawable.food2, "Gỏi cuốn", ""));
        foods.add(new FoodModel(R.drawable.food3, "Bún bò Huế", ""));
        foods.add(new FoodModel(R.drawable.food4, "Mì quảng", ""));
        foods.add(new FoodModel(R.drawable.food5, "Bánh canh", ""));
        foods.add(new FoodModel(R.drawable.food6, "Cơm tấm", ""));

        recyclerView.setAdapter(new FoodStaggeredAdapter(foods));

        return view;
    }
}
