package com.example.storysage;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BookDetailsActivity extends AppCompatActivity {

    private TextView tvTitle, tvAuthor, tvDescription;
    private ImageView ivCover;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details); // <--- ensure this layout has bookDescription

        // Find views by ID
        ivCover = findViewById(R.id.bookImage);
        tvTitle = findViewById(R.id.bookTitle);
        tvAuthor = findViewById(R.id.bookAuthor);
        tvDescription = findViewById(R.id.bookDescription);

        // Retrieve extras from Intent
        String title = getIntent().getStringExtra("title");
        String author = getIntent().getStringExtra("author");
        String description = getIntent().getStringExtra("description");
        int imageResId = getIntent().getIntExtra("imageResId", R.drawable.default_cover);

        // Populate views
        tvTitle.setText(title);
        tvAuthor.setText(author);
        tvDescription.setText(description);
        ivCover.setImageResource(imageResId);
    }
}
