package com.example.storysage;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.storysage.adapters.BookAdapter;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    // RecyclerViews for each category section
    private RecyclerView rvNewRelease, rvPopular, rvBestsellers, rvRomCom, rvHighestRated;
    private BookAdapter newReleaseAdapter, popularAdapter, bestsellersAdapter, romComAdapter, highestRatedAdapter;
    private List<Book> listNewRelease, listPopular, listBestsellers, listRomCom, listHighestRated;

    // Bottom Navigation View
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Initialize RecyclerViews
        rvNewRelease = findViewById(R.id.rvNewRelease);
        rvPopular = findViewById(R.id.rvPopular);
        rvBestsellers = findViewById(R.id.rvBestsellers);
        rvRomCom = findViewById(R.id.rvRomCom);
        rvHighestRated = findViewById(R.id.rvHighestRated);

        // Set horizontal layout managers
        rvNewRelease.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvPopular.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvBestsellers.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvRomCom.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvHighestRated.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        // Load sample books for each category
        listNewRelease = getNewReleaseBooks();
        listPopular = getPopularBooks();
        listBestsellers = getBestsellerBooks();
        listRomCom = getRomComBooks();
        listHighestRated = getHighestRatedBooks();

        // Set up adapters
        newReleaseAdapter = new BookAdapter(this, listNewRelease);
        popularAdapter = new BookAdapter(this, listPopular);
        bestsellersAdapter = new BookAdapter(this, listBestsellers);
        romComAdapter = new BookAdapter(this, listRomCom);
        highestRatedAdapter = new BookAdapter(this, listHighestRated);

        rvNewRelease.setAdapter(newReleaseAdapter);
        rvPopular.setAdapter(popularAdapter);
        rvBestsellers.setAdapter(bestsellersAdapter);
        rvRomCom.setAdapter(romComAdapter);
        rvHighestRated.setAdapter(highestRatedAdapter);

        // Set up Bottom Navigation
        bottomNavigationView = findViewById(R.id.bottom_navigation_view);
        bottomNavigationView.setSelectedItemId(R.id.nav_home);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                // Already in Dashboard
                return true;
            } else if (id == R.id.nav_explore) {
                startActivity(new Intent(DashboardActivity.this, ExploreActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (id == R.id.nav_library) {
                startActivity(new Intent(DashboardActivity.this, LibraryActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(DashboardActivity.this, ProfileActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }
            return false;
        });
    }

    private List<Book> getNewReleaseBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("The Midnight Library", "Matt Haig", "A novel about infinite choices and new beginnings.", R.drawable.the_midnight_library));
        books.add(new Book("Project Hail Mary", "Andy Weir", "A high-stakes interstellar rescue mission.", R.drawable.project_hail_mary));
        books.add(new Book("The Last Thing He Told Me", "Laura Dave", "A gripping mystery with family secrets.", R.drawable.the_last_thing_he_told_me));
        books.add(new Book("Malibu Rising", "Taylor Jenkins Reid", "A sun-soaked story of family and fame.", R.drawable.malibu_rising));
        books.add(new Book("Klara and the Sun", "Kazuo Ishiguro", "A futuristic tale of AI and humanity.", R.drawable.klara_and_the_sun));
        return books;
    }

    private List<Book> getPopularBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Where the Crawdads Sing", "Delia Owens", "A coming-of-age murder mystery.", R.drawable.where_the_crawdads_sing));
        books.add(new Book("The Vanishing Half", "Brit Bennett", "A story of twin sisters and racial identity.", R.drawable.the_vanishing_half));
        books.add(new Book("It Ends With Us", "Colleen Hoover", "An emotional modern romance.", R.drawable.it_ends_with_us));
        books.add(new Book("The Silent Patient", "Alex Michaelides", "A psychological thriller.", R.drawable.the_silent_patient));
        books.add(new Book("The Four Winds", "Kristin Hannah", "A historical epic about resilience.", R.drawable.the_four_winds));
        return books;
    }

    private List<Book> getBestsellerBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", "A magical adventure that captivated millions.", R.drawable.harry_potter));
        books.add(new Book("The Da Vinci Code", "Dan Brown", "A modern mystery steeped in conspiracy.", R.drawable.da_vinci_code));
        books.add(new Book("The Alchemist", "Paulo Coelho", "A fable about following your dreams.", R.drawable.the_alchemist));
        books.add(new Book("The Girl on the Train", "Paula Hawkins", "A suspenseful psychological thriller.", R.drawable.the_girl_on_the_train));
        books.add(new Book("The Subtle Art of Not Giving a F*ck", "Mark Manson", "A refreshing self-help guide.", R.drawable.subtle_art));
        return books;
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
