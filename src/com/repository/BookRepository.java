package com.repository;

import com.model.Book;

import java.util.ArrayList;

public class BookRepository {
    private ArrayList<Book> booksList= new ArrayList<>();
    private int idCounter = 1;

    public void saveBook(String bookTitle, String author, String category, boolean isAvailable){
        Book newBook = new Book(idCounter,bookTitle,author, category,isAvailable);
        booksList.add(newBook);
        idCounter++;
    }

    public  Book getBookById(int id){
        for(Book book: booksList){
            if(book.getId() == id){
                return book;
            }
        }
        return null;
    }

    public ArrayList<Book> getAllBooks(){
        return booksList;
    }

    public boolean deleteBookById(int id){
        for(Book book : booksList){
            if(book.getId() == id){
                booksList.remove(book);
                return true;
            }
        }
        return false;
    }

}
