package view;

import controller.BookController;
import controller.BorrowController;
import controller.ReturnController;
import model.Borrow;
import model.Return;
import java.util.List;
import java.util.Scanner;

public class ReturnView {
	private final Scanner scanner = new Scanner(System.in);
	
	private final ReturnController controller;
	private final BorrowController bookController;
	
	public ReturnView(ReturnController controller, BookController bookController, BorrowController bookController1) {
		this.controller = controller;
		this.bookController = bookController1;
	}
	
//	-------------------------------------------------------------------------------------------------------------------------
	int choice;
	
	public void  runReturn(){
		do {
			System.out.println("Book Management");
			System.out.println("-------------------------------");
			System.out.println("1. Return a book; ");
			System.out.println("2. View All returns;");
			System.out.println("0. Back");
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
					showBorrows();
					System.out.print("Select the ID of borrow to concerned: ");
					int borrowID = scanner.nextInt();
					Borrow borrow = bookController.findByID(borrowID);
					
					System.out.print("Enter the borrow number(ref): ");
					int number = scanner.nextInt();
					
					Return ret = new Return();
					ret.setBorrow(borrow);
					ret.setNumber(number);
					
					controller.save(ret);
					System.out.println("Return done successfully !");
				}
				case 2 -> {
					List<Return>returnList = controller.findAll();
					for (Return ret : returnList){
						System.out.println(ret);
					}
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
	private void showBorrows(){
		List<Borrow> bookList = bookController.findAll();
		for (Borrow borrow: bookList){
			System.out.println(borrow);
		}
	}
}
