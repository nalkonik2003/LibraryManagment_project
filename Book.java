package com.oop_projectTask;

public class Book {
	    private int bookId;
	    private String title;
	    private String author;
	    private int publicationYear;
	    private boolean isAvailable;

	    public Book(int bookId, String title, String author, int publicationYear) {
	        this.bookId = bookId;
	        this.title = title;
	        this.author = title;
	        this.author = author;
	        this.publicationYear = publicationYear;
	        this.isAvailable = true;
	    }

	    public int getBookId() {
	        return bookId;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public String getAuthor() {
	        return author;
	    }

	    public boolean isAvailable() {
	        return isAvailable;
	    }

	    public void issueBook() {
	        isAvailable = false;
	    }

	    public void returnBook() {
	        isAvailable = true;
	    }

	    public void displayBook() {
	        System.out.println("Book ID: " + bookId);
	        System.out.println("Title: " + title);
	        System.out.println("Author: " + author);
	        System.out.println("Year: " + publicationYear);
	        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
	        System.out.println("-------------------------");
	    }
	}
