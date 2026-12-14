package com.example.storysage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class CreateStoryActivity extends AppCompatActivity {
    private EditText storyTitleInput, storyContentInput;
    private Button saveStoryButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_story);

        storyTitleInput = findViewById(R.id.storyTitleInput);
        storyContentInput = findViewById(R.id.storyContentInput);
        saveStoryButton = findViewById(R.id.saveStoryButton);

        saveStoryButton.setOnClickListener(v -> {
            String title = storyTitleInput.getText().toString().trim();
            String content = storyContentInput.getText().toString().trim();
            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields!", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(this, "Story Saved Successfully!", Toast.LENGTH_SHORT).show();
            // TODO: Save story to Firebase or local database
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(CreateStoryActivity.this, DashboardActivity.class));
            } else if (id == R.id.nav_explore) {
                startActivity(new Intent(CreateStoryActivity.this, ExploreActivity.class));
            } else if (id == R.id.nav_library) {
                startActivity(new Intent(CreateStoryActivity.this, LibraryActivity.class));
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(CreateStoryActivity.this, ProfileActivity.class));
            }
            return true;
        });
    }
}
