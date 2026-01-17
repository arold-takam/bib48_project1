package controller;

import model.Borrow;
import service.BorrowService;

import java.util.List;

public class BorrowController {
	private final BorrowService service;
	
	public BorrowController(BorrowService service) {
		this.service = service;
	}
	
//	------------------------------------------------------------------------------------------------------------------------------
	public Borrow save(Borrow borrow){
		try {
			return service.save(borrow);
		}catch (IllegalArgumentException e){
			System.err.println(e.getMessage());
		}
		
		return null;
	}
	
	public Borrow update(Borrow newBorrow){
		try {
			return service.update(newBorrow);
		}catch (IllegalArgumentException e){
			System.err.println(e.getMessage());
		}
		
		return null;
	}
	
	public boolean delete(int borrowID){
		try {
			return service.delete(borrowID);
		}catch (IllegalArgumentException e){
			System.err.println(e.getMessage());
		}
		
		return false;
	}
	
//SEARCH METHODS-----------------------------------------------------------------------
	public Borrow findByID(int borrowID){
		return service.findByID(borrowID);
	}
	
	public Borrow findByNumber(long number){
		return service.findByNumber(number);
	}
	
	public List<Borrow> findAll(){
		return service.findAll();
	}
}
