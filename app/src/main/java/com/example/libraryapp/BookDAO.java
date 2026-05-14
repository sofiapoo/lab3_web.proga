package com.example.libraryapp;

import androidx.room.*;

import java.util.List;
@Dao
public interface BookDAO {
    @Query("SELECT * FROM book")
    List<Book> getAll();
    @Query("SELECT * FROM book WHERE id = :id LIMIT 1")
    Book findById(int id);
    @Query("SELECT * FROM book WHERE title LIKE :name LIMIT 1")
    Book findByName(String name);
    @Insert
    void insert(Book book);
    @Update
    void update(Book book);
    @Delete
    void delete(Book book);
}
