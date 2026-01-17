package view;

import controller.BookController;
import model.Book;
import myEnum.SortOrder;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class BookView {
	private final Scanner scanner = new Scanner(System.in);
	
	private final BookController controller;
	
	public BookView(BookController controller) {
		this.controller = controller;
	}
	
//	------------------------------------------------------------------------------------------------
	int choice;
	
	public void runBook(){
		do {
			System.out.println("Book Management");
			System.out.println("-------------------------------");
			System.out.println("1. Save a book; ");
			System.out.println("2. View All books;");
			System.out.println("3. Delete a book");
			System.out.println("4. Update a book");
			System.out.println("0. Back.");
			System.out.println("------------------------------");
			System.out.print("Enter your choice: ");
			if (scanner.hasNextInt()){
				choice = scanner.nextInt();;
			}else {
				System.err.println("Invalid choice, please try again.");
				scanner.next();
				
				choice = -1;
			}
			
			switch (choice){
				case 1-> {
					System.out.print("Enter  the title: ");
					String title = scanner.next();
					System.out.print("Enter the author: ");
					String author = scanner.next();
					
					Book book = new Book();
					book.setTitle(title);
					book.setAuthor(author);
					book.setISBN("ISBN");
					book.setPublishYear(LocalDate.now());
					book.setGender("gender");
					book.setBorrowed(false);
					
					if (controller.save(book) != null){
						System.out.println("Book saved successfully !");
					}
				}
				case 2 -> {
					showAllBooks();
				}
				case 3 ->{
					showAll();
					System.out.print("Enter the Book ID: ");
					int bookID = scanner.nextInt();
					
					if(controller.delete(bookID)){
						System.out.println("Book deleted successfully !");
					}
				}
				case 4 ->{
					updateBook();
				}
				case 0 ->{
					System.out.println("BACKING...");
				}
				default -> {
					System.out.println("Wrong choice, try again.");
				}
			}
		}while (choice != 0);
	}
	
//	UTILITIES METHODS---------------------------------------------------------------------------------------
	private void showAll(){
		List<Book>books = controller.findAll();
		for (Book book: books){
			System.out.println(book);
		}
	}
	
	private void showAllBooks(){
		System.out.print("Choose your display option...(1. Simple; 2. Display by title; 3. Display byAuthor; 4. Display by ISBN; 0. Back): ");
		if (scanner.hasNextInt()){
			choice = scanner.nextInt();;
		}else {
			System.err.println("Invalid choice, please try again.");
			scanner.next();
			
			choice = -1;
		}
		
		switch (choice){
			case 1->{
				showAll();
			}
			case 2->{
				System.out.print("Select your display order...(1. ASC; 2. DESC ;0. Back): ");
				if (scanner.hasNextInt()){
					choice = scanner.nextInt();;
				}else {
					System.err.println("Invalid choice, please try again.");
					scanner.next();
					
					choice = -1;
				}
				
				switch (choice){
					case 1 ->{
						List<Book>list = controller.bubbleSortByTitle(SortOrder.ASC);
						for (Book book:list){
							System.out.println(book);
						}
					}
					case 2 ->{
						List<Book>list = controller.bubbleSortByTitle(SortOrder.DESC);
						for (Book book:list){
							System.out.println(book);
						}
					}
					case 0 ->{
						System.out.println("BACKING...");
					}
					default -> {
						System.out.println("Wrong choice, try again.");
					}
				}
			}
			case 3 ->{
				System.out.println("This feature is not implemented yet.");
			}
			case 4 ->{
				System.out.println("This feature isn't implemented yet.");
			}
			case 0 ->{
				System.out.println("BACKING...");
			}
			default -> {
				System.out.println("Wrong choice, try again.");
			}
		}
	}
	
	private void  updateBook(){
		showAll();
		System.out.print("Enter the Book ID: ");
		int bookID = scanner.nextInt();
		
		Book book = controller.findByID(bookID);
		
		System.out.print("What modify? (1. Title, 2. Author, 3. ISBN, 0. Back): ");
		if (scanner.hasNextInt()){
			choice = scanner.nextInt();;
		}else {
			System.err.println("Invalid choice, please try again.");
			scanner.next();
			
			choice = -1;
		}
		
		switch (choice){
			case 1 -> {
				System.out.print("Enter the new title: ");
				String title = scanner.next();
				book.setTitle(title);
				
				controller.update(book);
				
				System.out.println("Book updated successfully !");
			}
			case 2 -> {
				System.out.print("Enter the new author: ");
				String author = scanner.next();
				book.setTitle(author);
				
				controller.update(book);
				
				System.out.println("Book updated successfully !");
			}
			case 3 -> {
				System.out.print("Enter the new ISBN: ");
				String ISBN = scanner.next();
				book.setISBN(ISBN);
				
				controller.update(book);
				
				System.out.println("Book updated successfully !");
			}
			case 0->{
				System.out.println("Backing...");
			}
			default -> {
				System.out.println("Wrong choice, try again.");
			}
		}
	}
}
