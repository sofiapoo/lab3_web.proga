package com.example.libraryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BookDetailActivity extends AppCompatActivity {
    private AppDatabase db;
    private int bookId = -1;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        db = Room.databaseBuilder(getApplicationContext(),
                AppDatabase.class, "library-database").build();

        EditText editTitle = findViewById(R.id.editTitle);
        EditText editAuthor = findViewById(R.id.editAuthor);
        EditText editYear = findViewById(R.id.editYear);
        EditText editGenre = findViewById(R.id.editGenre);
        EditText editPages = findViewById(R.id.editPages);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnDelete = findViewById(R.id.btnDelete);

        if (getIntent().hasExtra("id")) {
            bookId = getIntent().getIntExtra("id", -1);
            editTitle.setText(getIntent().getStringExtra("title"));
            editAuthor.setText(getIntent().getStringExtra("author"));
            editYear.setText(String.valueOf(getIntent().getIntExtra("year", 0)));
            editGenre.setText(getIntent().getStringExtra("genre"));
            editPages.setText(String.valueOf(getIntent().getIntExtra("pages", 0)));
        } else {
            btnDelete.setVisibility(View.GONE);
        }

        btnSave.setOnClickListener(v -> {
            try {
                String title = editTitle.getText().toString().trim();
                String author = editAuthor.getText().toString().trim();

                if (title.isEmpty() || author.isEmpty()) {
                    Toast.makeText(this, "Помилка: Заповніть обов'язкові поля", Toast.LENGTH_SHORT).show();
                    return;
                }

                int year = Integer.parseInt(editYear.getText().toString());
                if (year < 0 || year > 2026) {
                    Toast.makeText(this, "Некоректно введений рік.", Toast.LENGTH_SHORT).show();
                    return;
                }
                String genre = editGenre.getText().toString().trim();
                int pages = Integer.parseInt(editPages.getText().toString());

                int finalId = (bookId == -1) ? 0 : bookId;
                Book book = new Book(finalId, title, author, year, genre, pages);

                executorService.execute(() -> {
                    if (bookId == -1) {
                        db.bookDao().insert(book);
                    } else {
                        db.bookDao().update(book);
                    }
                    runOnUiThread(this::finish);
                });

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Помилка! Перевірте правильність числових даних.", Toast.LENGTH_LONG).show();
            }
        });

        btnDelete.setOnClickListener(v -> {
            if (bookId != -1) {
                executorService.execute(() -> {
                    Book bookToDelete = new Book(bookId, "", "", 0, "", 0);
                    db.bookDao().delete(bookToDelete);
                    runOnUiThread(this::finish);
                });
            }
        });
    }
}