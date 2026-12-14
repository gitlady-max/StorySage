package com.example.storysage;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.storysage.adapters.StoryAdapter;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StoryListActivity extends AppCompatActivity {
    private RecyclerView storyRecyclerView;
    private StoryAdapter storyAdapter;
    private List<Map<String, Object>> storyList;
    private FirebaseFirestore firestore;
    private FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_list);

        firestore = FirebaseFirestore.getInstance();
        firebaseAuth = FirebaseAuth.getInstance();

        storyRecyclerView = findViewById(R.id.storyRecyclerView);
        storyRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        storyList = new ArrayList<>();
        storyAdapter = new StoryAdapter(storyList, this);
        storyRecyclerView.setAdapter(storyAdapter);

        loadStories();
    }

    private void loadStories() {
        String userId = firebaseAuth.getCurrentUser().getUid();
        CollectionReference storiesRef = firestore.collection("Stories");

        storiesRef.whereEqualTo("author", userId)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        storyList.clear();
                        for (DocumentSnapshot document : task.getResult()) {
                            // Create a map from the document data
                            Map<String, Object> story = document.getData();
                            story.put("id", document.getId());
                            storyList.add(story);
                        }
                        storyAdapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(this, "Failed to load stories", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
