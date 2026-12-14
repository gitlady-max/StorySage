package com.example.storysage;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.storysage.fragments.NewReleaseFragment;
import com.example.storysage.fragments.PopularFragment;
import com.example.storysage.fragments.BestsellersFragment;
import com.example.storysage.fragments.RomComFragment;
import com.example.storysage.fragments.HighestRatedFragment;

public class DashboardCategoryPagerAdapter extends FragmentStateAdapter {
    public DashboardCategoryPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new NewReleaseFragment();
            case 1:
                return new PopularFragment();
            case 2:
                return new BestsellersFragment();
            case 3:
                return new RomComFragment();
            case 4:
                return new HighestRatedFragment();
            default:
                return new NewReleaseFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 5;
    }
}
