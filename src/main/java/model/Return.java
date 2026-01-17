package model;

public class Return {
	private static int cpt = 0;
	
	private int id;
	private int number;
	private Borrow borrow;
	
	public Return() {
		this.id = cpt ++;
	}
	
	public Return(int number, Borrow borrow) {
		this.number = number;
		this.borrow = borrow;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public int getNumber() {
		return number;
	}
	
	public void setNumber(int number) {
		this.number = number;
	}
	
	public Borrow getBorrow() {
		return borrow;
	}
	
	public void setBorrow(Borrow borrow) {
		this.borrow = borrow;
	}
	
	@Override
	public String toString() {
		return "Return{" + "id=" + id + ", number=" + number + ", borrow=" + borrow + '}';
	}
}
