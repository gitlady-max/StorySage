package com.example.storysage.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.storysage.Book;
import com.example.storysage.adapters.BookAdapter;
import com.example.storysage.R;
import java.util.ArrayList;
import java.util.List;

public class NewReleaseFragment extends Fragment {
    private RecyclerView recyclerView;
    private BookAdapter adapter;
    private List<Book> bookList;

    public NewReleaseFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_category_books, container, false);
        recyclerView = view.findViewById(R.id.recyclerViewCategory);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        bookList = getBooks();
        adapter = new BookAdapter(getContext(), bookList);
        recyclerView.setAdapter(adapter);
        return view;
    }

    private List<Book> getBooks() {
        List<Book> books = new ArrayList<>();
        // Sample books for New Releases (update drawable names as needed)
        books.add(new Book("The Midnight Library", "Matt Haig", "A novel about infinite choices.", R.drawable.the_midnight_library));
        books.add(new Book("Project Hail Mary", "Andy Weir", "A high-stakes interstellar rescue mission.", R.drawable.project_hail_mary));
        books.add(new Book("The Last Thing He Told Me", "Laura Dave", "A gripping mystery with family secrets.", R.drawable.the_last_thing_he_told_me));
        books.add(new Book("Malibu Rising", "Taylor Jenkins Reid", "A sun-soaked story of family and fame.", R.drawable.malibu_rising));
        books.add(new Book("Klara and the Sun", "Kazuo Ishiguro", "A futuristic tale of AI and humanity.", R.drawable.klara_and_the_sun));
        return books;
    }
}
