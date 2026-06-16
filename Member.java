package com.oop_projectTask;

public  class Member {
	    protected int memberId;
	    protected String name;
	    protected String phoneNumber;
	    protected int booksIssued;

	    public Member(int memberId, String name, String phoneNumber) {
	        this.memberId = memberId;
	        this.name = name;
	        this.phoneNumber = phoneNumber;
	        this.booksIssued = 0;
	    }

	    public int getMemberId() {
	        return memberId;
	    }

	    public int getBooksIssued() {
	        return booksIssued;
	    }

	    public void issueBook() {
	        booksIssued++;
	    }

	    public void returnBook() {
	        if (booksIssued > 0)
	            booksIssued--;
	    }

	    public int getBorrowLimit() {
	        return 0;
	    }

	    public void displayMember() {
	        System.out.println("Member ID: " + memberId);
	        System.out.println("Name: " + name);
	        System.out.println("Phone: " + phoneNumber);
	    }
	}
	   
	
	

