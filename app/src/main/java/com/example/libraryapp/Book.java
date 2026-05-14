package com.example.libraryapp;
import androidx.room.*;

@Entity(tableName = "book")
public class Book {
    @PrimaryKey(autoGenerate = true)
    private int id;
    @ColumnInfo(name = "title")
    private String title;
    @ColumnInfo(name = "author")
    private String author;
    @ColumnInfo(name = "year")
    private int year;
    @ColumnInfo(name = "genre")
    private String genre;
    @ColumnInfo(name = "pages")
    private int pages;

    public Book(int id, String title, String author, int year, String genre, int pages) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.genre = genre;
        this.pages = pages;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public String getGenre() { return genre; }
    public int getPages() { return pages; }

    @Override
    public String toString() {
        return title + " - " + author + " (" + year + ")";
    }
}
