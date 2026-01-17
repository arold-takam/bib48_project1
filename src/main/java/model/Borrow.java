package model;

public class Borrow {
	private static int  cpt = 0;
	
	private int id;
	private long number;
	private Book book;
	private Return aReturn;
	
	public Borrow() {
		this.id = cpt ++;
	}
	
	public Borrow(long number, Book book, Return aReturn) {
		this.number = number;
		this.book = book;
		this.aReturn = aReturn;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public long getNumber() {
		return number;
	}
	
	public void setNumber(long number) {
		this.number = number;
	}
	
	public Book getBook() {
		return book;
	}
	
	public void setBook(Book book) {
		this.book = book;
	}
	
	public Return getaReturn() {
		return aReturn;
	}
	
	public void setaReturn(Return aReturn) {
		this.aReturn = aReturn;
	}
	
	@Override
	public String toString() {
		return "Borrow{" + "id=" + id + ", number=" + number + ", book=" + book + '}';
	}
}
