package com.example.storysage;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.storysage.fragments.ClubsFragment;
import com.example.storysage.fragments.ListsFragment;
import com.example.storysage.fragments.PostsFragment;
import com.example.storysage.fragments.ReviewsFragment;
import com.example.storysage.fragments.StatsFragment;

public class ProfilePagerAdapter extends FragmentStateAdapter {
    private static final int NUM_TABS = 5;

    public ProfilePagerAdapter(@NonNull ProfileActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new StatsFragment();   // Real-time stats if needed
            case 1: return new ListsFragment();
            case 2: return new ReviewsFragment(); // Real-time reviews if needed
            case 3: return new ClubsFragment();
            case 4: return new PostsFragment();
            default: return new StatsFragment();  // Fallback
        }
    }

    @Override
    public int getItemCount() {
        return NUM_TABS;
    }
}
