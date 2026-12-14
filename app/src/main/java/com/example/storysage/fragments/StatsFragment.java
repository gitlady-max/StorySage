package com.example.storysage.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.storysage.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.*;

public class StatsFragment extends Fragment {
    private static final String TAG = "StatsFragment";

    private TextView tvReadingGoal;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private ListenerRegistration statsListener;

    public StatsFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_stats, container, false);
        tvReadingGoal = view.findViewById(R.id.tvReadingGoal);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        attachStatsListener();

        return view;
    }

    private void attachStatsListener() {
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) {
            Log.d(TAG, "No user logged in, skipping stats listener.");
            return;
        }

        // Example: user stats doc is at Users/{uid}/statsDoc
        db.collection("Users")
                .document(user.getUid())
                .collection("Stats") // or .document("statsDoc") if you store in a single doc
                .addSnapshotListener((QuerySnapshot snapshot, FirebaseFirestoreException e) -> {
                    if (e != null) {
                        Log.e(TAG, "Stats listener failed.", e);
                        return;
                    }
                    if (snapshot != null) {
                        // Suppose we store a "readingGoal" field in one doc
                        for (DocumentSnapshot doc : snapshot.getDocuments()) {
                            String readingGoal = doc.getString("readingGoal");
                            if (readingGoal != null) {
                                tvReadingGoal.setText("Your Reading Goal: " + readingGoal);
                            } else {
                                tvReadingGoal.setText("No reading goal set");
                            }
                        }
                    }
                });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (statsListener != null) {
            statsListener.remove();
        }
    }
}
