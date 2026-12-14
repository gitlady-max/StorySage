package com.example.storysage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class SimpleDashboardFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Simple content for the dashboard
        TextView tv = new TextView(getContext());
        tv.setText("Dashboard Content");
        tv.setTextSize(24);
        tv.setGravity(View.TEXT_ALIGNMENT_CENTER);
        return tv;
    }
}
