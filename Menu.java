package com.oop_projectTask;
import java.util.Scanner;
public class Menu {
	
        public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        Library library = new Library();

	        while (true) {

	            System.out.println("\n===== LIBRARY MENU =====");
	            System.out.println("1. Add Book");
	            System.out.println("2. View Books");
	            System.out.println("3. Register Member");
	            System.out.println("4. Issue Book");
	            System.out.println("5. Return Book");
	            System.out.println("6. Search Book");
	            System.out.println("7. Exit");

	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    System.out.print("Book ID: ");
	                    int bid = sc.nextInt();
	                    sc.nextLine();

	                    System.out.print("Title: ");
	                    String title = sc.nextLine();

	                    System.out.print("Author: ");
	                    String author = sc.nextLine();

	                    System.out.print("Publication Year: ");
	                    int year = sc.nextInt();

	                    library.addBook(new Book(bid, title, author, year));
	                    break;

	                case 2:
	                    library.viewBooks();
	                    break;

	                case 3:
	                    System.out.print("Member ID: ");
	                    int mid = sc.nextInt();
	                    sc.nextLine();

	                    System.out.print("Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Phone: ");
	                    String phone = sc.nextLine();

	                    System.out.println("1. Student");
	                    System.out.println("2. Teacher");
	                    int type = sc.nextInt();

	                    if (type == 1) {
	                        library.registerMember(
	                                new Student(mid, name, phone));
	                    } else {
	                        library.registerMember(
	                                new Teacher(mid, name, phone));
	                    }
	                    break;

	                case 4:
	                    System.out.print("Book ID: ");
	                    int issueBookId = sc.nextInt();

	                    System.out.print("Member ID: ");
	                    int issueMemberId = sc.nextInt();

	                    library.issueBook(issueBookId, issueMemberId);
	                    break;

	                case 5:
	                    System.out.print("Book ID: ");
	                    int returnBookId = sc.nextInt();

	                    System.out.print("Member ID: ");
	                    int returnMemberId = sc.nextInt();

	                    library.returnBook(returnBookId, returnMemberId);
	                    break;

	                case 6:
	                    System.out.println("1. Search by ID");
	                    System.out.println("2. Search by Title");
	                    System.out.println("3. Search by Author");

	                    int searchChoice = sc.nextInt();
	                    sc.nextLine();

	                    if (searchChoice == 1) {

	                        System.out.print("Enter Book ID: ");
	                        int id = sc.nextInt();

	                        Book book = library.searchBookById(id);

	                        if (book != null)
	                            book.displayBook();
	                        else
	                            System.out.println("Book not found.");

	                    } else if (searchChoice == 2) {

	                        System.out.print("Enter Title: ");
	                        String t = sc.nextLine();

	                        library.searchBookByTitle(t);

	                    } else if (searchChoice == 3) {

	                        System.out.print("Enter Author: ");
	                        String a = sc.nextLine();

	                        library.searchBookByAuthor(a);
	                    }
	                    break;

	                case 7:
	                    System.out.println("Thank You!");
	                    sc.close();
	                    return;

	                default:
	                    System.out.println("Invalid Choice");
	            }
	        }
	    }
	

}