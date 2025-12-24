package com.controller;

import com.model.Book;
import com.service.BookService;

import java.util.ArrayList;

public class BookController {
    private BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    public void saveBook(String bookTitle, String author, String category, boolean isAvailable){
        bookService.saveBook(bookTitle,author,category,isAvailable);
    }

    public void getAllBooks() {
        ArrayList<Book> books = bookService.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }


    public Book getBookById(int id){
        return bookService.getBookById(id);
    }

    public boolean deleteBookById(int id){
        return bookService.deleteBookById(id);
    }
}
