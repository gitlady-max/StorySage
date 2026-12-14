package com.example.storysage;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.storysage.fragments.ReadingListsFragment;

public class LibraryPagerAdapter extends FragmentStateAdapter {
    public LibraryPagerAdapter(@NonNull LibraryActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return new ReadingListsFragment();
    }

    @Override
    public int getItemCount() {
        return 1;
    }
}
