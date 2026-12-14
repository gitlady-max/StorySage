package com.example.storysage;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class EditStoryActivity extends AppCompatActivity {
    private EditText editTitle, editContent;
    private Button saveButton;
    private FirebaseFirestore firestore;
    private String storyId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_story);

        firestore = FirebaseFirestore.getInstance();
        editTitle = findViewById(R.id.editTitle);
        editContent = findViewById(R.id.editContent);
        saveButton = findViewById(R.id.saveButton);

        storyId = getIntent().getStringExtra("storyId");
        loadStoryDetails();

        saveButton.setOnClickListener(v -> saveStory());
    }

    private void loadStoryDetails() {
        DocumentReference docRef = firestore.collection("Stories").document(storyId);
        docRef.get().addOnSuccessListener(documentSnapshot -> {
            if (documentSnapshot.exists()) {
                editTitle.setText(documentSnapshot.getString("title"));
                editContent.setText(documentSnapshot.getString("content"));
            }
        });
    }

    private void saveStory() {
        String newTitle = editTitle.getText().toString().trim();
        String newContent = editContent.getText().toString().trim();
        if (newTitle.isEmpty() || newContent.isEmpty()) {
            Toast.makeText(this, "Fields cannot be empty!", Toast.LENGTH_SHORT).show();
            return;
        }
        DocumentReference docRef = firestore.collection("Stories").document(storyId);
        docRef.update("title", newTitle, "content", newContent)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Story updated!", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Update failed!", Toast.LENGTH_SHORT).show());
    }
}
