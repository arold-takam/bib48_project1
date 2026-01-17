package view;

import java.util.Scanner;

public class HomeView {
	private Scanner scanner = new Scanner(System.in);
	
	private final BookView bookView;
	private final BorrowView borrowView;
	private final HistoryView historyView;
	private final ReturnView returnView;
	
	public HomeView(BookView bookView, BorrowView borrowView, HistoryView historyView, ReturnView returnView) {
		this.bookView = bookView;
		this.borrowView = borrowView;
		this.historyView = historyView;
		this.returnView = returnView;
	}
	
//	---------------------------------------------------------------------------------------------------------------------------------------
	int choice;
	
	public void run(){
		do {
			System.out.println("------------WELCOME------------");
			System.out.println("Library Management");
			System.out.println("-------------------------------");
			System.out.println("1. Manage Book; ");
			System.out.println("2. Manage Borrow;");
			System.out.println("3. Manage History");
			System.out.println("4. Manage Return");
			System.out.println("0. Quit the app.");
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
					bookView.runBook();;
				}
				case 2 -> {
					borrowView.runBorrow();;
				}
				case 3 -> {
					historyView.runHistory();
				}
				case 4 -> {
					returnView.runReturn();
				}
				case 0 ->{
					System.out.println("GOOD BYE !!!!!!!!!!!!!!!!!!...");
				}
				default -> {
					System.out.println("Wrong choice, try again.");
				}
			}
		}while (choice != 0);
	}
}
