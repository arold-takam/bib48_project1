package view;

import controller.BookController;
import controller.BorrowController;
import model.Book;
import model.Borrow;
import java.util.List;
import java.util.Scanner;

public class BorrowView {
	private final Scanner scanner = new Scanner(System.in);
	
	private final BorrowController controller;
	private final BookController bookController;
	
	public BorrowView(BorrowController controller, BookController bookController) {
		this.controller = controller;
		this.bookController = bookController;
	}
	
	//	-------------------------------------------------------------------------------------------------------------------------------------
	int choice;
	
	public void runBorrow(){
		do {
			System.out.println("Borrow Management");
			System.out.println("-------------------------------");
			System.out.println("1. Save a borrow; ");
			System.out.println("2. View All borrows;");
			System.out.println("3. Delete a borrow");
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
				case 1 -> {
					borrowBook();
				}
				case 2 -> {
					List<Borrow>list = controller.findAll();
					for (Borrow borrow: list){
						System.out.println(borrow);
					}
				}
				case 3 -> {
					System.out.println("This feature is not implement yet.");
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
	private void borrowBook(){
		showBooks();
		System.out.print("Enter the Id of to borrow: ");
		int bookID = scanner.nextInt();
		Book book = bookController.findByID(bookID);
		
		System.out.print("Enter the borrow number(ref): ");
		long number = scanner.nextLong();
		
		Borrow borrow = new Borrow();
		borrow.setBook(book);
		borrow.setNumber(number);
		
		controller.save(borrow);
		System.out.println("Borrow done successfully !");
	}
	private void showBooks(){
		List<Book>bookList = bookController.findAll();
		for (Book book: bookList){
			System.out.println(book);
		}
	}
}
