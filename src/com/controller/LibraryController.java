package com.controller;

import com.service.LibraryService;

public class LibraryController {
    private LibraryService libraryService;

    public LibraryController(LibraryService libraryService){
        this.libraryService = libraryService;
    }

    public void issueBook(int bookId, int memberId){
        libraryService.issueBook(bookId, memberId);
    }

    public void returnBook(int bookId, int memberId){
        libraryService.returnBook(bookId, memberId);
    }
}
