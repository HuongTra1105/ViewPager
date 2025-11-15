package com.example.viewpager.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.viewpager.FragmentFoodGrid;
import com.example.viewpager.FragmentFoodList;
import com.example.viewpager.FragmentFoodStaggered;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new FragmentFoodList();
            case 1: return new FragmentFoodGrid();
            case 2: return new FragmentFoodStaggered();
        }
        return new FragmentFoodList();
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
