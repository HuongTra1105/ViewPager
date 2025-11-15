package com.example.viewpager;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.viewpager.adapter.FoodListAdapter;
import com.example.viewpager.adapter.FoodModel;

import java.util.ArrayList;
import java.util.List;

public class FragmentFoodList extends Fragment {

    RecyclerView recyclerView;
    FoodListAdapter adapter;

    public FragmentFoodList() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_food_list, container, false);

        recyclerView = view.findViewById(R.id.recyclerFoodList);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<FoodModel> foods = new ArrayList<>();
        foods.add(new FoodModel(R.drawable.food1, "Bánh mì", "Món truyền thống Việt Nam"));
        foods.add(new FoodModel(R.drawable.food2, "Gỏi cuốn", "Sự kết hợp hài hòa giữa các nguyên liệu tươi ngon, giàu dinh dưỡng và không chứa dầu mỡ. "));
        foods.add(new FoodModel(R.drawable.food3, "Bún bò Huế", "Đậm đà hương vị"));
        foods.add(new FoodModel(R.drawable.food4, "Mì quảng", "Món truyền thống Việt Nam"));
        foods.add(new FoodModel(R.drawable.food5, "Bánh canh", "Thơm ngon khó cưỡng"));
        foods.add(new FoodModel(R.drawable.food6, "Cơm tấm", "Là món ăn truyền thống của Việt Nam làm từ gạo tấm (gạo vỡ) "));
        adapter = new FoodListAdapter(foods);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
