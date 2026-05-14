package com.example.libraryapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    private AppDatabase db;
    private ListView listView;
    private List<Book> books = new ArrayList<>();
    private ArrayAdapter<Book> adapter;

    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = Room.databaseBuilder(getApplicationContext(),
                AppDatabase.class, "library-database").build();

        listView = findViewById(R.id.listViewBooks);
        Button btnAdd = findViewById(R.id.btnAddBook);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, books);
        listView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BookDetailActivity.class);
            startActivity(intent);
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Book selectedBook = books.get(position);
            Intent intent = new Intent(MainActivity.this, BookDetailActivity.class);
            intent.putExtra("id", selectedBook.getId());
            intent.putExtra("title", selectedBook.getTitle());
            intent.putExtra("author", selectedBook.getAuthor());
            intent.putExtra("year", selectedBook.getYear());
            intent.putExtra("genre", selectedBook.getGenre());
            intent.putExtra("pages", selectedBook.getPages());
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBooks();
    }

    private void loadBooks() {
        executorService.execute(() -> {
            List<Book> dbBooks = db.bookDao().getAll();
            runOnUiThread(() -> {
                books.clear();
                books.addAll(dbBooks);
                adapter.notifyDataSetChanged();
            });
        });
    }
}