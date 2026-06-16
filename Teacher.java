package com.oop_projectTask;

public class Teacher extends Member {

	    public Teacher(int memberId, String name, String phoneNumber) {
	        super(memberId, name, phoneNumber);
	    }

	    @Override
	    public int getBorrowLimit() {
	        return 5;
	    }

	    @Override
	    public void displayMember() {
	        super.displayMember();
	        System.out.println("Type: Teacher");
	        System.out.println("Limit: " + getBorrowLimit());
	        System.out.println("-------------------------");
	    }
	}



