import controller.BookController;
import controller.BorrowController;
import controller.HistoryController;
import controller.ReturnController;
import repository.BookRepository;
import repository.BorrowRepository;
import repository.HistoryRepository;
import repository.ReturnRepository;
import service.BookService;
import service.BorrowService;
import service.HistoryService;
import service.ReturnService;
import view.*;

public class Main {
	static HistoryRepository historyRepository = new HistoryRepository();
	static HistoryService historyService = new HistoryService(historyRepository);
	static HistoryController historyController = new HistoryController(historyService);
	static HistoryView historyView = new HistoryView(historyController);
	
	static BookRepository bookRepository = new BookRepository();
	static BookService bookService = new BookService(bookRepository, historyService);
	static BookController bookController = new BookController(bookService);
	static BookView bookView = new BookView(bookController);
	
	static BorrowRepository borrowRepository = new BorrowRepository();
	static BorrowService borrowService = new BorrowService(borrowRepository, historyService);
	static BorrowController borrowController = new BorrowController(borrowService);
	static BorrowView borrowView = new BorrowView(borrowController, bookController);
	
	static ReturnRepository returnRepository = new ReturnRepository();
	static ReturnService returnService = new ReturnService(returnRepository, historyRepository);
	static ReturnController returnController = new ReturnController(returnService);
	static ReturnView returnView = new ReturnView(returnController, bookController, borrowController);
	
	static HomeView view = new HomeView(bookView, borrowView, historyView, returnView);
	
	public static void main(String args[]) {
		view.run();
	}
}
