package com.example.storysage;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.storysage.adapters.StoryAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TeenageLoveActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private StoryAdapter adapter;
    private List<Map<String, Object>> storyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teenage_love);

        recyclerView = findViewById(R.id.recyclerViewTeenageLove);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        storyList = new ArrayList<>();
        loadTeenageLoveBooks();

        adapter = new StoryAdapter(storyList, this);
        recyclerView.setAdapter(adapter);
    }

    private void loadTeenageLoveBooks() {
        storyList.add(createStory("You've Reached Sam", "Dustin Thao", R.drawable.youve_reached_sam));
        storyList.add(createStory("Better Than the Movies", "Lynn Painter", R.drawable.better_than_movie));
        storyList.add(createStory("Heart Bones", "Colleen Hoover", R.drawable.heart_bones));
        adapter.notifyDataSetChanged();
    }

    private Map<String, Object> createStory(String title, String genre, int imageResId) {
        Map<String, Object> story = new HashMap<>();
        story.put("title", title);
        story.put("genre", genre);
        story.put("imageResId", imageResId);
        return story;
    }
}
