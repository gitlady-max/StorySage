package com.example.storysage;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class LibraryActivity extends AppCompatActivity {
    private ViewPager2 libraryViewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_library);

        libraryViewPager = findViewById(R.id.libraryViewPager);
        libraryViewPager.setAdapter(new LibraryPagerAdapter(this));

        // Updated ID: shared_bottom_nav, matching your XML
        BottomNavigationView bottomNavigationView = findViewById(R.id.shared_bottom_nav);
        bottomNavigationView.setSelectedItemId(R.id.nav_library);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, DashboardActivity.class));
                return true;
            } else if (id == R.id.nav_explore) {
                startActivity(new Intent(this, ExploreActivity.class));
                return true;
            } else if (id == R.id.nav_library) {
                return true; // Already in Library
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }
}
