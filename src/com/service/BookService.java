package com.service;

import com.model.Book;
import com.repository.BookRepository;

import java.util.ArrayList;

public class BookService {
    private BookRepository booksRepository;

    public BookService(BookRepository booksRepository){
        this.booksRepository = booksRepository;
    }

    public void saveBook(String bookTitle, String author, String category, boolean isAvailable){
        booksRepository.saveBook(bookTitle, author, category, isAvailable);
    }

    public Book getBookById(int id){
        Book book = booksRepository.getBookById(id);
        return book;
    }

    public ArrayList<Book> getAllBooks(){
        return booksRepository.getAllBooks();
    }

    public boolean deleteBookById(int id){
        return booksRepository.deleteBookById(id);
    }
}
