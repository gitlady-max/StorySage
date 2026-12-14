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

public class PopularFragment extends Fragment {
    private RecyclerView recyclerView;
    private BookAdapter adapter;
    private List<Book> bookList;

    public PopularFragment() {}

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
        // Sample Popular Books:
        books.add(new Book("Where the Crawdads Sing", "Delia Owens", "A coming-of-age murder mystery.", R.drawable.where_the_crawdads_sing));
        books.add(new Book("The Vanishing Half", "Brit Bennett", "A story of twin sisters and racial identity.", R.drawable.the_vanishing_half));
        books.add(new Book("It Ends With Us", "Colleen Hoover", "An emotional modern romance.", R.drawable.it_ends_with_us));
        books.add(new Book("The Silent Patient", "Alex Michaelides", "A psychological thriller.", R.drawable.the_silent_patient));
        books.add(new Book("The Four Winds", "Kristin Hannah", "A historical epic about resilience.", R.drawable.the_four_winds));
        return books;
    }
}
