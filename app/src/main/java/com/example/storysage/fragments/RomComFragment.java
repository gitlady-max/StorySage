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

public class RomComFragment extends Fragment {
    private RecyclerView recyclerView;
    private BookAdapter adapter;
    private List<Book> bookList;

    public RomComFragment() {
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
        bookList = getRomComBooks();
        adapter = new BookAdapter(getContext(), bookList);
        recyclerView.setAdapter(adapter);
        return view;
    }

    private List<Book> getRomComBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("To All the Boys I've Loved Before", "Jenny Han", "A sweet teen romance.", R.drawable.to_all_boys));
        books.add(new Book("Crazy Rich Asians", "Kevin Kwan", "A glamorous, humorous love story.", R.drawable.crazy_rich_asians));
        books.add(new Book("The Hating Game", "Sally Thorne", "A witty office romance.", R.drawable.the_hating_game));
        books.add(new Book("Attachments", "Rainbow Rowell", "A quirky modern romance.", R.drawable.attachments));
        books.add(new Book("The Kiss Quotient", "Helen Hoang", "A charming and unconventional love story.", R.drawable.the_kiss_quotient));
        return books;
    }
}
