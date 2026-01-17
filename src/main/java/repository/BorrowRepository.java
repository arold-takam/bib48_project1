package repository;

import model.Borrow;
import java.util.ArrayList;
import java.util.List;

public class BorrowRepository {
	private final List<Borrow> borrowList = new ArrayList<>();
	
//	----------------------------------------------------------------------------------------------
	public Borrow save(Borrow borrow){
		borrowList.add(borrow);
		
		return borrow;
	}
	
	public Borrow update(Borrow newBorrow){
		for (Borrow borrow: borrowList){
			if (borrow.getId() == newBorrow.getId()){
				int index = borrowList.indexOf(borrow);
				borrowList.set(index, newBorrow);
				
				return newBorrow;
			}
		}
		
		return null;
	}
	
	public boolean delete(int borrowID){
		for (Borrow borrow : borrowList){
			if (borrow.getId() == borrowID){
				borrowList.remove(borrow);
				
				return true;
			}
		}
		
		return  false;
	}
	
//BORROW METHODS-----------------------------------------------------------------------
	public Borrow findByID(int borrowID){
		for (Borrow borrow: borrowList){
			if (borrow.getId() == borrowID){
				return borrow;
			}
		}
		
		return null;
	}
	
	public Borrow findByNumber(long number){
		for (Borrow borrow: borrowList){
			if (borrow.getNumber() == number){
				return borrow;
			}
		}
		
		return null;
	}
	
	public List<Borrow>findAll(){
		return borrowList;
	}
}
