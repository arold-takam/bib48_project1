package service;

import model.Book;
import model.History;
import myEnum.Operation;
import myEnum.SortOrder;
import myEnum.Status;
import repository.BookRepository;
import java.util.List;

public class BookService {
	private final BookRepository repository;
	private final HistoryService historyService;
	
	public BookService(BookRepository repository, HistoryService historyService) {
		this.repository = repository;
		this.historyService = historyService;
	}

//CRUD METHODS------------------------------------------------------------------------
	public Book save(Book book){
		if (book == null || book.getTitle().isBlank()){
			saveStory(Operation.CREATE, Status.FAIL);
			
			throw new IllegalArgumentException("This book is invalid.");
		}
		Book existingBook = repository.findByTitle(book.getTitle());
		if (existingBook != null && existingBook.getId() != book.getId()){
			saveStory(Operation.UPDATE, Status.FAIL);
			
			throw new IllegalArgumentException("This title is already took.");
		}
		
		saveStory(Operation.CREATE, Status.SUCCESS);
		
		return repository.save(book);
	}
	
	public Book update(Book newBook){
		Book existingBook = repository.findByTitle(newBook.getTitle());
		if (existingBook != null && existingBook.getId() != newBook.getId()){
			saveStory(Operation.UPDATE, Status.FAIL);
			
			throw new IllegalArgumentException("This title is already took.");
		}
		
		saveStory(Operation.UPDATE, Status.SUCCESS);
		
		return repository.update(newBook);
	}
	
	public boolean delete(int bookID){
		if (!repository.existById(bookID)){
			saveStory(Operation.DELETE, Status.FAIL);
			
			throw new IllegalArgumentException("No book found with id: "+ bookID);
		}
		
		saveStory(Operation.DELETE, Status.SUCCESS);
		
		return repository.delete(bookID);
	}

//	FIND METHODS---------------------------------------------------------------------------
	public List<Book> findAll(){
		return repository.findAll();
	}
	
	public Book findByID(int bookID){
		return repository.findById(bookID);
	}
	
	public Book findByTitle(String title){
		return repository.findByTitle(title);
	}
	
	public Book findByAuthor(String author){
		return repository.findByAuthor(author);
	}
	
	public Book findByISBN(String ISBN){
		return repository.findByISBN(ISBN);
	}

//	SORTING METHODS-------------------------------------------------------------------------------
	public List<Book>bubbleSortByTitle(SortOrder sortOrder){
		return repository.bubbleSortByTitle(sortOrder);
	}
	
	public List<Book>selectionSortByAuthor(SortOrder sortOrder){
		return repository.selectionSortByAuthor(sortOrder);
	}
	
	public List<Book>quickSortByISBN(SortOrder sortOrder){
		return repository.quickSortByISBN(sortOrder);
	}
	
//	UTILITIES METHODS----------------------------------------------------------------------------------
	private void saveStory(Operation operation, Status status){
		History history = new History(operation, status);
		
		historyService.save(history);
	}
}
