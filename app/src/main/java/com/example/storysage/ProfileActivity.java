package com.example.storysage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.viewpager2.widget.ViewPager2;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class ProfileActivity extends AppCompatActivity {
    private static final String TAG = "ProfileActivity";

    private TabLayout profileTabLayout;
    private ViewPager2 profileViewPager;
    private ProfilePagerAdapter pagerAdapter;

    private TextView profileName;
    private Button logoutButton;
    private BottomNavigationView bottomNavigationView;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // UI elements
        profileName = findViewById(R.id.profileName);
        logoutButton = findViewById(R.id.logoutButton);
        bottomNavigationView = findViewById(R.id.bottomNavigationView);

        // Setup TabLayout + ViewPager2
        profileTabLayout = findViewById(R.id.profileTabLayout);
        profileViewPager = findViewById(R.id.profileViewPager);

        pagerAdapter = new ProfilePagerAdapter(this);
        profileViewPager.setAdapter(pagerAdapter);

        new TabLayoutMediator(profileTabLayout, profileViewPager, (tab, position) -> {
            switch (position) {
                case 0: tab.setText("Stats"); break;
                case 1: tab.setText("Lists"); break;
                case 2: tab.setText("Reviews"); break;
                case 3: tab.setText("Clubs"); break;
                case 4: tab.setText("Posts"); break;
            }
        }).attach();

        // Load the user's name in real-time or once
        loadUserProfile();

        // Handle logout
        logoutButton.setOnClickListener(v -> performLogout());

        // Setup bottom nav if you want to navigate away from Profile
        bottomNavigationView.setSelectedItemId(R.id.nav_profile);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, DashboardActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_explore) {
                startActivity(new Intent(this, ExploreActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_library) {
                startActivity(new Intent(this, LibraryActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_profile) {
                // Already here
                return true;
            }
            return false;
        });
    }

    private void loadUserProfile() {
        FirebaseUser user = mAuth.getCurrentUser();
        if (user != null) {
            String uid = user.getUid();
            DocumentReference docRef = db.collection("Users").document(uid);
            docRef.get().addOnSuccessListener(documentSnapshot -> {
                if (documentSnapshot.exists()) {
                    String name = documentSnapshot.getString("name");
                    if (name != null && !name.isEmpty()) {
                        profileName.setText(name);
                    } else {
                        profileName.setText("Guest");
                    }
                } else {
                    profileName.setText("User Not Found");
                }
            }).addOnFailureListener(e -> {
                profileName.setText("Error Loading");
                Log.e(TAG, "Error fetching user data", e);
            });
        } else {
            profileName.setText("No User Logged In");
        }
    }

    private void performLogout() {
        mAuth.signOut();
        startActivity(new Intent(ProfileActivity.this, AuthActivity.class));
        finish();
    }
}
