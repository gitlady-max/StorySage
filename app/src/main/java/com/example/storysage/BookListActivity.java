package com.example.storysage;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.storysage.adapters.BookAdapter;

import java.util.ArrayList;
import java.util.List;

public class BookListActivity extends AppCompatActivity {
    private static final String TAG = "BookListActivity";
    private RecyclerView recyclerView;
    private BookAdapter bookAdapter;
    private List<Book> bookList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_list);

        // Adjust this ID to match your layout's RecyclerView ID
        recyclerView = findViewById(R.id.recyclerViewTeenageLove);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Category passed from ExploreActivity must match exactly one of the cases below
        String category = getIntent().getStringExtra("category");
        Log.d(TAG, "Received category: " + category);

        bookList = getBooksForCategory(category);
        Log.d(TAG, "Number of books in list: " + bookList.size());

        bookAdapter = new BookAdapter(this, bookList);
        recyclerView.setAdapter(bookAdapter);
    }

    private List<Book> getBooksForCategory(String category) {
        List<Book> books = new ArrayList<>();
        if (category == null) {
            Log.e(TAG, "Category is null!");
            return books;
        }

        switch (category) {
            case "Teenage Love":
                books.add(new Book("You've Reached Sam", "Dustin Thao", "A heart-wrenching love story.", R.drawable.youve_reached_sam));
                books.add(new Book("Better Than the Movies", "Lynn Painter", "A cute romantic comedy.", R.drawable.better_than_movie));
                books.add(new Book("Heart Bones", "Colleen Hoover", "A deep love story with emotions.", R.drawable.heart_bones));
                books.add(new Book("To All the Boys I've Loved Before", "Jenny Han", "A sweet high school romance.", R.drawable.to_all_boys));
                books.add(new Book("The Summer I Turned Pretty", "Jenny Han", "A summer love triangle.", R.drawable.summer_pretty));
                break;
            case "Spiritual":
                books.add(new Book("The Power of Now", "Eckhart Tolle", "A guide to spiritual enlightenment.", R.drawable.power_of_now));
                books.add(new Book("A New Earth", "Eckhart Tolle", "Awakening to your life's purpose.", R.drawable.a_new_earth));
                books.add(new Book("The Untethered Soul", "Michael A. Singer", "Let go of limitations.", R.drawable.untethered_soul));
                books.add(new Book("The Miracle of Mindfulness", "Thich Nhat Hanh", "Mindfulness in everyday life.", R.drawable.miracle_mindfulness));
                books.add(new Book("Journey to Self", "Unknown", "An exploration of inner spirituality.", R.drawable.journey_to_self));
                break;
            case "Self-Help & Motivational":
                books.add(new Book("The 7 Habits of Highly Effective People", "Stephen Covey", "Success principles for personal growth.", R.drawable.seven_habits));
                books.add(new Book("How to Win Friends and Influence People", "Dale Carnegie", "Improve your social skills.", R.drawable.win_friends));
                books.add(new Book("Atomic Habits", "James Clear", "Build better habits.", R.drawable.atomic_habits));
                books.add(new Book("Think and Grow Rich", "Napoleon Hill", "The power of thought in achieving wealth.", R.drawable.think_and_grow_rich));
                books.add(new Book("The Power of Positive Thinking", "Norman Vincent Peale", "Harnessing the power of optimism.", R.drawable.positive_thinking));
                break;
            case "Romance":
                books.add(new Book("Pride and Prejudice", "Jane Austen", "A classic romance.", R.drawable.pride_prejudice));
                books.add(new Book("Me Before You", "Jojo Moyes", "A modern love story.", R.drawable.me_before_you));
                books.add(new Book("The Notebook", "Nicholas Sparks", "An enduring love story.", R.drawable.the_notebook));
                books.add(new Book("Outlander", "Diana Gabaldon", "Time-travel romance set in Scotland.", R.drawable.outlander));
                books.add(new Book("The Time Traveler's Wife", "Audrey Niffenegger", "A love that transcends time.", R.drawable.time_travelers_wife));
                break;
            case "Horror":
                books.add(new Book("It", "Stephen King", "A terrifying tale.", R.drawable.it));
                books.add(new Book("The Shining", "Stephen King", "A haunted hotel and descent into madness.", R.drawable.the_shining));
                books.add(new Book("Bird Box", "Josh Malerman", "A post-apocalyptic horror.", R.drawable.bird_box));
                books.add(new Book("Pet Sematary", "Stephen King", "A horror story about reanimated dead.", R.drawable.pet_sematary));
                books.add(new Book("Dracula", "Bram Stoker", "The classic vampire tale.", R.drawable.dracula));
                break;
            case "Children's":
                books.add(new Book("Charlotte's Web", "E.B. White", "A tale of friendship on a farm.", R.drawable.charlottes_web));
                books.add(new Book("Matilda", "Roald Dahl", "A brilliant girl with extraordinary powers.", R.drawable.matilda));
                books.add(new Book("The Very Hungry Caterpillar", "Eric Carle", "A beloved classic for young children.", R.drawable.hungry_caterpillar));
                books.add(new Book("Where the Wild Things Are", "Maurice Sendak", "An imaginative journey of a young boy.", R.drawable.wild_things));
                books.add(new Book("The Gruffalo", "Julia Donaldson", "A rhyming tale of a mouse and a mythical creature.", R.drawable.gruffalo));
                break;
            case "Poetry":
                books.add(new Book("Milk and Honey", "Rupi Kaur", "A collection of raw, honest poetry.", R.drawable.milk_and_honey));
                books.add(new Book("The Waste Land", "T.S. Eliot", "A modernist masterpiece.", R.drawable.waste_land));
                books.add(new Book("Selected Poems", "Various", "A curated collection of poems.", R.drawable.selected_poems));
                books.add(new Book("The Collected Poems", "Various", "An anthology of poetic works.", R.drawable.collected_poems));
                books.add(new Book("Leaves of Grass", "Walt Whitman", "A celebration of the human spirit.", R.drawable.leaves_of_grass));
                break;
            case "Academic Romance":
                books.add(new Book("The Kiss Quotient", "Helen Hoang", "A modern romance about unconventional love.", R.drawable.the_kiss_quotient));
                books.add(new Book("The Soulmate Equation", "Christina Lauren", "A smart, science-based romance.", R.drawable.the_soulmate_equation));
                books.add(new Book("Love on the Brain", "Ali Hazelwood", "A heartfelt modern romance with a twist.", R.drawable.love_on_the_brain));
                books.add(new Book("Lessons in Chemistry", "Bonnie Garmus", "A story of science, cooking, and love.", R.drawable.lessons_in_chemistry));
                books.add(new Book("The Rosie Project", "Graeme Simsion", "A quirky romance by a genetics professor.", R.drawable.the_rosie_project));
                break;
            case "Indian Stories":
                books.add(new Book("The White Tiger", "Aravind Adiga", "A dark perspective on modern India.", R.drawable.white_tiger));
                books.add(new Book("Midnight's Children", "Salman Rushdie", "Magic realism meets historical India.", R.drawable.midnights_children));
                books.add(new Book("The God of Small Things", "Arundhati Roy", "A story of family, love, and tragedy.", R.drawable.god_of_small_things));
                books.add(new Book("Train to Pakistan", "Khushwant Singh", "A historical tale set during Partition.", R.drawable.train_to_pakistan));
                books.add(new Book("A Suitable Boy", "Vikram Seth", "A sweeping romance across India.", R.drawable.suitable_boy));
                break;
            case "Mystery":
                books.add(new Book("Sherlock Holmes: The Complete Novels", "Arthur Conan Doyle", "Mysteries solved by the legendary detective.", R.drawable.sherlock_holmes));
                books.add(new Book("In the Woods", "Tana French", "A mystery set in the Irish woods.", R.drawable.in_the_woods));
                books.add(new Book("The Da Vinci Code", "Dan Brown", "A modern mystery full of conspiracies.", R.drawable.da_vinci_code));
                books.add(new Book("Gone Girl", "Gillian Flynn", "A psychological thriller.", R.drawable.gone_girl));
                books.add(new Book("The Girl with the Dragon Tattoo", "Stieg Larsson", "A gripping mystery.", R.drawable.girl_dragon_tattoo));
                break;
            case "Dark Romance":
                books.add(new Book("Fifty Shades of Grey", "E. L. James", "A controversial dark romance.", R.drawable.fifty_shades));
                books.add(new Book("Dark Lover", "Jill Myles", "A gothic romance with dark twists.", R.drawable.dark_lover));
                books.add(new Book("Twilight", "Stephenie Meyer", "A supernatural romance between a vampire and a human.", R.drawable.twilight));
                books.add(new Book("Dangerous Lies", "Unknown", "A tale of dark secrets and betrayal.", R.drawable.dangerous_lies));
                books.add(new Book("Broken Hearts", "Unknown", "A story of love lost and regained.", R.drawable.broken_hearts));
                break;
            default:
                books.add(new Book("No Books Available", "N/A", "There are no books in this category.", R.drawable.default_cover));
                break;
        }
        return books;
    }
}
