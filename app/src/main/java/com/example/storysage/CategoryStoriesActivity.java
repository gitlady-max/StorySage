package com.example.storysage;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CategoryStoriesActivity extends AppCompatActivity {
    private TextView categoryTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_stories);

        categoryTitle = findViewById(R.id.categoryTitle);
        String category = getIntent().getStringExtra("category");
        if (category != null) {
            categoryTitle.setText(category);
        }
    }
}
