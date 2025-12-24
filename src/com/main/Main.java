package com.main;

import com.controller.BookController;
import com.controller.LibraryController;
import com.controller.MemberController;
import com.repository.BookRepository;
import com.repository.MemberRepository;
import com.service.BookService;
import com.service.LibraryService;
import com.service.MemberService;

import java.util.Scanner;

public class Main {
    public static void displayOptions(){
        System.out.println("1. Add Book");
        System.out.println("2. View Books");
        System.out.println("3. Add Member");
        System.out.println("4. View Members");
        System.out.println("5. Issue Book");
        System.out.println("6. Return Book");
        System.out.println("7. Get Book By ID");
        System.out.println("8. Get Member By ID");
        System.out.println("9. Exit");
    }
    public static void main(String[] args){
        BookRepository bookRepository = new BookRepository();
        BookService bookService = new BookService(bookRepository);
        BookController bookController = new BookController(bookService);
        MemberRepository memberRepository = new MemberRepository();
        MemberService memberService = new MemberService(memberRepository);
        MemberController memberController = new MemberController(memberService);
        LibraryService libraryService = new LibraryService(bookService, memberService);
        LibraryController libraryController = new LibraryController(libraryService);
        Scanner sc = new Scanner(System.in);
        while(true){
            displayOptions();
            int option = sc.nextInt();
            sc.nextLine();
            if(option == 1){
                System.out.println("Enter book title: ");
                String bookTitle = sc.nextLine();
                System.out.println("Enter author name: ");
                String author = sc.nextLine();
                System.out.println("Enter category: ");
                String category = sc.nextLine();
                System.out.println("Enter is available: ");
                boolean isAvailable = sc.nextBoolean();
                sc.nextLine();
                bookController.saveBook(bookTitle,author,category,isAvailable);
                System.out.println("Book is added to the library");
            }
            else if(option == 2){
                bookController.getAllBooks();
            }
            else if(option == 3){
                System.out.println("Enter member name: ");
                String name = sc.nextLine();
                System.out.println("Enter email: ");
                String email = sc.nextLine();
                System.out.println("Enter is active: ");
                boolean active = sc.nextBoolean();
                sc.nextLine();
                memberController.saveMember(name,email,active);
                System.out.println("Member is added to the Members List of Library.");
            }
            else if(option == 4){
                memberController.getAllMembers();
            }
            else if(option == 5){
                System.out.println("Enter book id: ");
                int bookId = sc.nextInt();
                System.out.println("Enter member id: ");
                int memberId = sc.nextInt();
                libraryController.issueBook(bookId,memberId);
                sc.nextLine();
            }
            else if(option == 6){
                System.out.println("Enter book id: ");
                int bookId = sc.nextInt();
                System.out.println("Enter member id: ");
                int memberId = sc.nextInt();
                libraryController.returnBook(bookId,memberId);
                sc.nextLine();

            }
            else if(option == 7){
                System.out.println("Enter book id to get book details: ");
                int bookId = sc.nextInt();
                System.out.println(bookController.getBookById(bookId));
                sc.nextLine();
            }
            else if(option == 8){
                System.out.println("Enter member id to get member details: ");
                int memberId = sc.nextInt();
                System.out.println(memberController.getMemberById(memberId));
                sc.nextLine();
            }
            else if(option == 9){
                System.out.println("Exited from Library management console");
                break;
            }
        }
    }
}
