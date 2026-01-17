package repository;

import model.Book;
import myEnum.SortOrder;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {
	private final List<Book> bookList = new ArrayList<>();
	
	public Book save(Book book){
		bookList.add(book);
		
		return book;
	}
	
	public Book update(Book newBook){
		for (Book book: bookList){
			if (book.getId() == newBook.getId()){
				int index = bookList.indexOf(book);
				
				bookList.set(index, newBook);
				return newBook;
			}
		}
		
		return null;
	}
	
	public boolean delete(int bookID){
		return bookList.removeIf(book -> book.getId() == bookID);
	}
	
//	FIND METHODS---------------------------------------------------------------------------
	public List<Book>findAll(){
		return bookList;
	}
	
	public Book findById(int bookID){
		for (Book book: bookList){
			if (book.getId() == bookID){
				return book;
			}
		}
		
		return null;
	}
	
	public Book findByTitle(String title){
		for (Book book: bookList){
			if (book.getTitle().equalsIgnoreCase(title)){
				return book;
			}
		}
		
		return null;
	}
	
	public Book findByAuthor(String author){
		for (Book book: bookList){
			if (book.getAuthor().equalsIgnoreCase(author)){
				return book;
			}
		}
		
		return null;
	}
	
	public Book findByISBN(String ISBN){
		for (Book book: bookList){
			if (book.getISBN().equalsIgnoreCase(ISBN)){
				return book;
			}
		}
		
		return null;
	}
	
//	SORTING METHODS-------------------------------------------------------------------------------
	public List<Book>bubbleSortByTitle(SortOrder sortOrder){
		List<Book>sortedList  = new ArrayList<>(bookList);
		int n = sortedList.size();
		
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				String title1 = sortedList.get(j).getTitle();
				String title2 = sortedList.get(j + 1).getTitle();
				
				boolean condition = (sortOrder == SortOrder.ASC) ?
					title1.compareToIgnoreCase(title2) > 0
					: title1.compareToIgnoreCase(title2) < 0;
				
				if (condition){
					Book temp = sortedList.get(j);
					sortedList.set(j, sortedList.get(j+1));
					sortedList.set(j + 1, temp);
				}
			}
		}
		
		return sortedList;
	}
	
	public List<Book>selectionSortByAuthor(SortOrder sortOrder){
		List<Book>sortedList = new ArrayList<>(bookList);
		int n = sortedList.size();
		
		for (int i = 0; i < n - 1; i++) {
			int targetIndex = i;
			
			for (int j = i + 1; j < n; j++) {
				String author1 = sortedList.get(j).getAuthor();
				String author2 = sortedList.get(targetIndex).getAuthor();
				
				boolean condition = (sortOrder == SortOrder.ASC)
					? author1.compareToIgnoreCase(author2) < 0
					: author1.compareToIgnoreCase(author2) > 0;
				if (condition){
					targetIndex = j;
				}
			}
			
			if (targetIndex != i){
				Book temp = sortedList.get(i);
				sortedList.set(i, sortedList.get(targetIndex));
				sortedList.set(targetIndex, temp);
			}
		}
		
		return sortedList;
	}
	
	public List<Book>quickSortByISBN(SortOrder sortOrder){
		List<Book>sortedList = new ArrayList<>(bookList);
		if ((!sortedList.isEmpty())){
			quickSortRecursive(sortedList, 0, sortedList.size() - 1, sortOrder);
		}
		
		return sortedList;
	}
	
	//	EXISTING METHODS------------------------------------------------------------------------
	public boolean existById(int bookID){
		for (Book book: bookList){
			if (book.getId() == bookID){
				return true;
			}
		}
		
		return false;
	}
	
//	UTILITIES METHODS----------------------------------------------------------------------------------
	private void quickSortRecursive(List<Book> sortedList, int low, int high, SortOrder sortOrder) {
		if (low < high){
			int pi = partition(sortedList, low, high, sortOrder);
			
			quickSortRecursive(sortedList, low, pi - 1, sortOrder);
			quickSortRecursive(sortedList, pi + 1, high, sortOrder);
		}
	}
	
	private int partition(List<Book> sortedList, int low, int high, SortOrder sortOrder) {
		String pivot  = sortedList.get(high).getISBN();
		int i = (low - 1);
		
		for (int j = low; j < high; j++) {
			String currentISBN = sortedList.get(j).getISBN();
			
			boolean condition = (sortOrder == SortOrder.ASC)
				? currentISBN.compareTo(pivot) <= 0
				: currentISBN.compareTo(pivot) >= 0;
			if (condition){
				i++;
				Book temp = sortedList.get(i);
				sortedList.set(i, sortedList.get(j));
				sortedList.set(j, temp);
			}
		}
		
		Book temp = sortedList.get(i + 1);
		sortedList.set(i, sortedList.get(high));
		sortedList.set(high, temp);
		
		return i + 1;
	}
}
