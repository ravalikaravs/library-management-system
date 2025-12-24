package com.model;

public class Book {
    private final int bookid;
    private final String bookTitle;
    private final String author;
    private final String category;
    private boolean isAvailable;

    public Book(int bookid, String bookTitle, String author, String category, boolean isAvailable){
        this.bookid = bookid;
        this.bookTitle = bookTitle;
        this.author = author;
        this.category = category;
        this.isAvailable = isAvailable;
    }

    public int getId(){
        return bookid;
    }

    @Override
    public String toString(){
        return "Book Title: "+bookTitle + " , author: "+author+" , category: "+category+" , isBookAvailable: "+isAvailable;
    }

    public void markAsIssued(){
        isAvailable = false;
    }

    public boolean isAvailable(){
        return isAvailable;
    }

    public void markAsReturned(){
        isAvailable = true;
    }
}
