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

public class HighestRatedFragment extends Fragment {
    private RecyclerView recyclerView;
    private BookAdapter adapter;
    private List<Book> bookList;

    public HighestRatedFragment() {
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
        bookList = getHighestRatedBooks();
        adapter = new BookAdapter(getContext(), bookList);
        recyclerView.setAdapter(adapter);
        return view;
    }

    private List<Book> getHighestRatedBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("1984", "George Orwell", "A dystopian classic.", R.drawable.nineteen_eighty_four));
        books.add(new Book("Pride and Prejudice", "Jane Austen", "A timeless romance and social critique.", R.drawable.pride_and_prejudice));
        books.add(new Book("The Book Thief", "Markus Zusak", "A moving story set during WWII.", R.drawable.the_book_thief));
        books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", "A portrait of the Jazz Age.", R.drawable.the_great_gatsby));
        books.add(new Book("A Man Called Ove", "Fredrik Backman", "A heartwarming story of unexpected friendship.", R.drawable.a_man_called_ove));
        return books;
    }
}
