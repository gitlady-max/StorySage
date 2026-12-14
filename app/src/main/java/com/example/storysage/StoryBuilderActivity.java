package com.example.storysage;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.app.ProgressDialog;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class StoryBuilderActivity extends AppCompatActivity {
    private EditText storyTitle, storyPrompt, storyContent;
    private Button generateStoryButton, uploadImageButton, saveStoryButton;
    private ImageView selectedImage;
    private FirebaseAuth firebaseAuth;
    private FirebaseFirestore firestore;
    private FirebaseStorage firebaseStorage;
    private Uri imageUri;
    private ProgressDialog progressDialog;
    private static final int PICK_IMAGE_REQUEST = 1;
    private static final String OPENAI_API_KEY = "your_openai_api_key";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_builder);

        firebaseAuth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();
        firebaseStorage = FirebaseStorage.getInstance();
        progressDialog = new ProgressDialog(this);

        storyTitle = findViewById(R.id.storyTitle);
        storyPrompt = findViewById(R.id.storyPrompt);
        storyContent = findViewById(R.id.storyContent);
        generateStoryButton = findViewById(R.id.generateStoryButton);
        uploadImageButton = findViewById(R.id.uploadImageButton);
        saveStoryButton = findViewById(R.id.saveStoryButton);
        selectedImage = findViewById(R.id.selectedImage);

        generateStoryButton.setOnClickListener(v -> generateStory());
        uploadImageButton.setOnClickListener(v -> pickImage());
        saveStoryButton.setOnClickListener(v -> saveStory());
    }

    private void generateStory() {
        String prompt = storyPrompt.getText().toString().trim();
        if (prompt.isEmpty()) {
            Toast.makeText(this, "Please enter a prompt!", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage("Generating story...");
        progressDialog.show();

        OkHttpClient client = new OkHttpClient();
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("model", "text-davinci-003");
            jsonObject.put("prompt", prompt);
            jsonObject.put("max_tokens", 500);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        RequestBody body = RequestBody.create(jsonObject.toString(), MediaType.get("application/json"));
        Request request = new Request.Builder()
                .url("https://api.openai.com/v1/completions")
                .header("Authorization", "Bearer " + OPENAI_API_KEY)
                .post(body)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    Toast.makeText(StoryBuilderActivity.this, "Failed to generate story", Toast.LENGTH_SHORT).show();
                });
            }
            @Override
            public void onResponse(Call call, Response response) throws IOException {
                progressDialog.dismiss();
                try {
                    JSONObject jsonResponse = new JSONObject(response.body().string());
                    String storyText = jsonResponse.getJSONArray("choices").getJSONObject(0).getString("text");
                    runOnUiThread(() -> storyContent.setText(storyText));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void pickImage() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();
            selectedImage.setImageURI(imageUri);
            selectedImage.setVisibility(View.VISIBLE);
        }
    }

    private void saveStory() {
        String title = storyTitle.getText().toString().trim();
        String content = storyContent.getText().toString().trim();
        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "Please enter a title and content!", Toast.LENGTH_SHORT).show();
            return;
        }
        Map<String, Object> storyData = new HashMap<>();
        storyData.put("title", title);
        storyData.put("content", content);
        storyData.put("author", firebaseAuth.getCurrentUser().getUid());

        firestore.collection("Stories").add(storyData)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Story saved!", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Failed to save story", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
