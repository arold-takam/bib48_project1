package model;

import java.time.LocalDate;
import java.util.List;

public class Book {
	private static int cpt = 1;
	
	private int id;
	private String title;
	private String author;
	private String ISBN;
	private LocalDate publishYear;
	private String gender;
	private boolean isBorrowed;
	private List<Borrow> borrowList;
	
	public Book() {
		this.id = cpt ++;
	}
	
	public Book(String title, String author, String ISBN, LocalDate publishYear, String gender, boolean isBorrowed, List<Borrow> borrowList) {
		this.title = title;
		this.author = author;
		this.ISBN = ISBN;
		this.publishYear = publishYear;
		this.gender = gender;
		this.isBorrowed = isBorrowed;
		this.borrowList = borrowList;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public void setAuthor(String author) {
		this.author = author;
	}
	
	public String getISBN() {
		return ISBN;
	}
	
	public void setISBN(String ISBN) {
		this.ISBN = ISBN;
	}
	
	public LocalDate getPublishYear() {
		return publishYear;
	}
	
	public void setPublishYear(LocalDate publishYear) {
		this.publishYear = publishYear;
	}
	
	public String getGender() {
		return gender;
	}
	
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	public boolean isBorrowed() {
		return isBorrowed;
	}
	
	public void setBorrowed(boolean borrowed) {
		isBorrowed = borrowed;
	}
	
	public List<Borrow> getBorrowList() {
		return borrowList;
	}
	
	public void setBorrowList(List<Borrow> borrowList) {
		this.borrowList = borrowList;
	}
	
	public void addBorrow(Borrow borrow){
		borrowList.add(borrow);
	}
	
	public void removeBorrow(int borrowID){
		for (Borrow borrow: borrowList){
			if (borrow.getId() == borrowID){
				borrowList.remove(borrowID);
			}
		}
	}
	
	@Override
	public String toString() {
		return "Book{" +"id=" + id + ", title='" + title  + ", author='" + author+ ", ISBN='" + ISBN + ", publishYear=" + publishYear + ", gender='" + gender  + ", isBorrowed=" + isBorrowed + '}';
	}
}
