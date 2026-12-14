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

public class BestsellersFragment extends Fragment {
    private RecyclerView recyclerView;
    private BookAdapter adapter;
    private List<Book> bookList;

    public BestsellersFragment() {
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
        bookList = getBestsellerBooks();
        adapter = new BookAdapter(getContext(), bookList);
        recyclerView.setAdapter(adapter);
        return view;
    }

    private List<Book> getBestsellerBooks() {
        List<Book> books = new ArrayList<>();
        // Sample bestseller suggestions—update the drawable names as per your resources.
        books.add(new Book("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", "A magical adventure that captivated millions.", R.drawable.harry_potter));
        books.add(new Book("The Da Vinci Code", "Dan Brown", "A modern mystery steeped in conspiracy.", R.drawable.da_vinci_code));
        books.add(new Book("The Alchemist", "Paulo Coelho", "A fable about following your dreams.", R.drawable.the_alchemist));
        books.add(new Book("The Girl on the Train", "Paula Hawkins", "A suspenseful psychological thriller.", R.drawable.the_girl_on_the_train));
        books.add(new Book("The Subtle Art of Not Giving a F*ck", "Mark Manson", "A refreshing self-help guide.", R.drawable.subtle_art));
        return books;
    }
}
