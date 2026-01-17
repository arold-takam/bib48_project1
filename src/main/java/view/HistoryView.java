package view;

import controller.HistoryController;
import model.History;

import java.util.List;
import java.util.Scanner;

public class HistoryView {
	private final Scanner scanner = new Scanner(System.in);
	
	private final HistoryController controller;
	
	public HistoryView(HistoryController controller) {
		this.controller = controller;
	}
	
//	------------------------------------------------------------------------------------------------------------------------------
	int choice;
	
	public void runHistory(){
		do {
			System.out.println("History Management");
			System.out.println("-------------------------------");
			System.out.println("1. View All history;");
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
					List<History>list = controller.findAll();
					for (History history: list){
						System.out.println(history);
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
}
