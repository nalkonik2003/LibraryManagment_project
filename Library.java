package com.oop_projectTask;

public class Library {
	    private Book[] books = new Book[50];
	    private Member[] members = new Member[50];

	    private int bookCount = 0;
	    private int memberCount = 0;

	    public void addBook(Book book) {
	        books[bookCount++] = book;
	        System.out.println("Book Added Successfully!");
	    }

	    public void registerMember(Member member) {
	        members[memberCount++] = member;
	        System.out.println("Member Registered Successfully!");
	    }

	    public void viewBooks() {
	        if (bookCount == 0) {
	            System.out.println("No books available.");
	            return;
	        }

	        for (int i = 0; i < bookCount; i++) {
	            books[i].displayBook();
	        }
	    }

	    public Book searchBookById(int id) {
	        for (int i = 0; i < bookCount; i++) {
	            if (books[i].getBookId() == id)
	                return books[i];
	        }
	        return null;
	    }

	    public void searchBookByTitle(String title) {
	        boolean found = false;

	        for (int i = 0; i < bookCount; i++) {
	            if (books[i].getTitle().equalsIgnoreCase(title)) {
	                books[i].displayBook();
	                found = true;
	            }
	        }

	        if (!found)
	            System.out.println("Book not found.");
	    }

	    public void searchBookByAuthor(String author) {
	        boolean found = false;

	        for (int i = 0; i < bookCount; i++) {
	            if (books[i].getAuthor().equalsIgnoreCase(author)) {
	                books[i].displayBook();
	                found = true;
	            }
	        }

	        if (!found)
	            System.out.println("Book not found.");
	    }

	    public Member searchMember(int id) {
	        for (int i = 0; i < memberCount; i++) {
	            if (members[i].getMemberId() == id)
	                return members[i];
	        }
	        return null;
	    }

	    public void issueBook(int bookId, int memberId) {

	        Book book = searchBookById(bookId);
	        Member member = searchMember(memberId);

	        if (book == null || member == null) {
	            System.out.println("Invalid Book ID or Member ID.");
	            return;
	        }

	        if (!book.isAvailable()) {
	            System.out.println("Book already issued.");
	            return;
	        }

	        if (member.getBooksIssued() >= member.getBorrowLimit()) {
	            System.out.println("Borrow limit reached.");
	            return;
	        }

	        book.issueBook();
	        member.issueBook();

	        System.out.println("Book issued successfully.");
	    }

	    public void returnBook(int bookId, int memberId) {

	        Book book = searchBookById(bookId);
	        Member member = searchMember(memberId);

	        if (book == null || member == null) {
	            System.out.println("Invalid Book ID or Member ID.");
	            return;
	        }

	        book.returnBook();
	        member.returnBook();

	        System.out.println("Book returned successfully.");
	    }
	}


