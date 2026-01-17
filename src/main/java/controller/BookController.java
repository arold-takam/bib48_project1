package controller;

import model.Book;
import myEnum.SortOrder;
import service.BookService;
import java.util.List;

public class BookController {
	private final BookService service;
	
	public BookController(BookService service) {
		this.service = service;
	}
	
	//CRUD METHODS------------------------------------------------------------------------
	public Book save(Book book){
		try {
			return service.save(book);
		}catch (IllegalArgumentException e){
			System.err.println(e.getMessage());
		}
		return null;
	}
	
	public Book update(Book newBook){
		try {
			return service.update(newBook);
		}catch (IllegalArgumentException e){
			System.err.println(e.getMessage());
		}
		
		return null;
	}
	
	public boolean delete(int bookID){
		try {
			return service.delete(bookID);
		}catch (IllegalArgumentException e){
			System.err.println(e.getMessage());
		}
		
		return false;
	}
	
	//	FIND METHODS---------------------------------------------------------------------------
	public List<Book> findAll(){
		return service.findAll();
	}
	
	public Book findByID(int bookID){
		return service.findByID(bookID);
	}
	
	public Book findByTitle(String title){
		return service.findByTitle(title);
	}
	
	public Book findByAuthor(String author){
		return service.findByAuthor(author);
	}
	
	public Book findByISBN(String ISBN){
		return service.findByISBN(ISBN);
	}
	
//	SORTING METHODS-------------------------------------------------------------------------------
	public List<Book>bubbleSortByTitle(SortOrder sortOrder){
		return service.bubbleSortByTitle(sortOrder);
	}
	
	public List<Book>selectionSortByAuthor(SortOrder sortOrder){
		return service.selectionSortByAuthor(sortOrder);
	}
	
	public List<Book>quickSortByISBN(SortOrder sortOrder){
		return service.quickSortByISBN(sortOrder);
	}
}
