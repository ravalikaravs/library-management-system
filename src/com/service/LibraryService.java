package com.service;

import com.exception.*;
import com.model.Book;
import com.model.Member;

public class LibraryService {
    private BookService bookService;
    private MemberService memberService;

    public LibraryService(BookService bookService, MemberService memberService){
        this.bookService = bookService;
        this.memberService = memberService;
    }

    public void issueBook(int bookId, int memberId){
        Book book = bookService.getBookById(bookId);
        if(book == null){
            throw new BookNotFoundException("Book with ID "+bookId+" not found.");
        }
        Member member = memberService.getMemberById(memberId);
        if(member == null){
            throw new MemberNotFoundException("Member with ID "+memberId+" not found.");
        }

        if(!book.isAvailable()){
            throw new BookNotAvailableException("Book is not available");
        }
        if(!member.isActive()){
            throw new InactiveMemberException("Member is not Active");
        }
        book.markAsIssued();
        member.markAsInactive();
    }

    public void returnBook(int bookId, int memberId){
        Book book = bookService.getBookById(bookId);
        Member member = memberService.getMemberById(memberId);
        if(book == null){
            throw new BookNotFoundException("Book with ID "+bookId+" not found.");
        }
        if(member == null){
            throw new MemberNotFoundException("Member with ID "+memberId+" not found.");
        }
        if(book.isAvailable()){
            throw new BookAlreadyReturnedException("Book with ID "+bookId+" not found.");
        }
        book.markAsReturned();
        member.markAsActive();

    }
}
