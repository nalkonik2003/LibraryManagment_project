package com.oop_projectTask;

public class Student extends Member {

	    public Student(int memberId, String name, String phoneNumber) {
	        super(memberId, name, phoneNumber);
	    }

	    @Override
	    public int getBorrowLimit() {
	        return 2;
	    }

	    @Override
	    public void displayMember() {
	        super.displayMember();
	        System.out.println("Type: Student");
	        System.out.println("Limit: " + getBorrowLimit());
	        System.out.println("-------------------------");
	    }
	}
	

