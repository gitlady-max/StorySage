package com.example.storysage.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.storysage.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.*;

public class ReviewsFragment extends Fragment {
    private static final String TAG = "ReviewsFragment";

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private ListenerRegistration reviewsListener;

    public ReviewsFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reviews, container, false);
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
        attachReviewsListener();
        return view;
    }

    private void attachReviewsListener() {
        if (mAuth.getCurrentUser() == null) {
            Log.d(TAG, "No user logged in, skipping reviews listener.");
            return;
        }
        String uid = mAuth.getCurrentUser().getUid();
        db.collection("Users")
                .document(uid)
                .collection("reviews")
                .addSnapshotListener((QuerySnapshot snapshot, FirebaseFirestoreException e) -> {
                    if (e != null) {
                        Log.e(TAG, "Reviews listener failed.", e);
                        return;
                    }
                    if (snapshot != null) {
                        // TODO: parse the user's reviews and update the UI
                        // e.g. storing them in a list or a RecyclerView
                        Log.d(TAG, "Reviews updated: " + snapshot.size());
                    }
                });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (reviewsListener != null) {
            reviewsListener.remove();
        }
    }
}
