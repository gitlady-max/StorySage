package com.example.storysage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ExploreActivity extends AppCompatActivity {
    private static final String TAG = "ExploreActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore); // Ensure this is your updated layout

        // Setup category buttons (assume these methods are defined to open the book list)
        setupCategoryButton(R.id.btnTeenageLove, "Teenage Love");
        setupCategoryButton(R.id.btnSpiritual, "Spiritual");
        setupCategoryButton(R.id.btnSelfHelp, "Self-Help & Motivational");
        setupCategoryButton(R.id.btnRomance, "Romance");
        setupCategoryButton(R.id.btnHorror, "Horror");
        setupCategoryButton(R.id.btnChildrens, "Children's");
        setupCategoryButton(R.id.btnPoetry, "Poetry");
        setupCategoryButton(R.id.btnAcademicRomance, "Academic Romance");
        setupCategoryButton(R.id.btnIndianStories, "Indian Stories");
        setupCategoryButton(R.id.btnMystery, "Mystery");
        setupCategoryButton(R.id.btnDarkRomance, "Dark Romance");

        // Set up the BottomNavigationView to work as shared among screens
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        // Set the current selection to Explore
        bottomNavigationView.setSelectedItemId(R.id.nav_explore);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(ExploreActivity.this, DashboardActivity.class));
                return true;
            } else if (id == R.id.nav_explore) {
                // Already in ExploreActivity
                return true;
            } else if (id == R.id.nav_library) {
                startActivity(new Intent(ExploreActivity.this, LibraryActivity.class));
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(ExploreActivity.this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    private void setupCategoryButton(int buttonId, final String categoryName) {
        Button button = findViewById(buttonId);
        if (button != null) {
            button.setOnClickListener(v -> {
                Log.d(TAG, "Category clicked: " + categoryName);
                openBookList(categoryName);
            });
        }
    }

    private void openBookList(String category) {
        Intent intent = new Intent(ExploreActivity.this, BookListActivity.class);
        intent.putExtra("category", category);
        startActivity(intent);
    }
}
