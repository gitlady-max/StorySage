package com.example.storysage.fragments;


import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.example.storysage.CurrentlyReadingActivity;
import com.example.storysage.DidNotFinishActivity;
import com.example.storysage.FinishedActivity;
import com.example.storysage.NewListActivity;
import com.example.storysage.WantToReadActivity;
import com.example.storysage.R;

public class ReadingListsFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reading_lists, container, false);
        Button btnWantToRead = view.findViewById(R.id.btn_want_to_read);
        Button btnCurrentlyReading = view.findViewById(R.id.btn_currently_reading);
        Button btnFinished = view.findViewById(R.id.btn_finished);
        Button btnDidNotFinish = view.findViewById(R.id.btn_did_not_finish);
        Button btnNewList = view.findViewById(R.id.btn_new_list);

        btnWantToRead.setOnClickListener(v -> startActivity(new Intent(getActivity(), WantToReadActivity.class)));
        btnCurrentlyReading.setOnClickListener(v -> startActivity(new Intent(getActivity(), CurrentlyReadingActivity.class)));
        btnFinished.setOnClickListener(v -> startActivity(new Intent(getActivity(), FinishedActivity.class)));
        btnDidNotFinish.setOnClickListener(v -> startActivity(new Intent(getActivity(), DidNotFinishActivity.class)));
        btnNewList.setOnClickListener(v -> startActivity(new Intent(getActivity(), NewListActivity.class)));

        return view;
    }
}
