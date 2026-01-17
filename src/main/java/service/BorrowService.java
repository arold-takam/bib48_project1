package service;

import model.Borrow;
import model.History;
import myEnum.Operation;
import myEnum.Status;
import repository.BorrowRepository;

import java.util.List;

public class BorrowService {
	private final BorrowRepository repository;
	private final HistoryService historyService;
	
	public BorrowService(BorrowRepository repository, HistoryService historyService) {
		this.repository = repository;
		this.historyService = historyService;
	}
	
//	----------------------------------------------------------------------------------------------------------------------------
	public Borrow save(Borrow borrow){
		if (borrow == null){
			saveStory(Operation.BORROW, Status.FAIL);
			
			throw new IllegalArgumentException("This borrow is invalid, try again.");
		}
		if (borrow.getBook().isBorrowed()){
			saveStory(Operation.BORROW, Status.FAIL);
			
			throw new IllegalArgumentException("This book is already borrowed.");
		}
		
		Borrow existingBorrow = repository.findByNumber(borrow.getNumber());
		if (existingBorrow != null && borrow.getId() != existingBorrow.getId()){
			saveStory(Operation.BORROW, Status.FAIL);
			
			throw new IllegalArgumentException("This number is already taken: "+existingBorrow.getNumber());
		}
		
		borrow.getBook().setBorrowed(true);
		
		saveStory(Operation.BORROW, Status.SUCCESS);
		
		return repository.save(borrow);
	}
	
	public Borrow update(Borrow newBorrow){
		if (newBorrow == null){
			saveStory(Operation.UPDATE_BORROW, Status.FAIL);
			
			throw new IllegalArgumentException("This borrow is invalid, try again.");
		}
		
		Borrow existingBorrow = repository.findByNumber(newBorrow.getNumber());
		if (newBorrow.getId() != existingBorrow.getId()){
			saveStory(Operation.UPDATE_BORROW, Status.FAIL);
			
			throw new IllegalArgumentException("This number is already taken: "+existingBorrow.getNumber());
		}
		
		return repository.update(newBorrow);
	}
	
	public boolean delete(int borrowID){
		Borrow borrow = repository.findByID(borrowID);
		if (borrow == null){
			saveStory(Operation.DELETE_BORROW, Status.FAIL);
			
			throw new IllegalArgumentException("No borrow found with the Id: "+borrowID);
		}
		if (borrow.getBook().isBorrowed()){
			saveStory(Operation.DELETE_BORROW, Status.FAIL);
			
			throw new IllegalArgumentException("This borrow is already in progress.");
		}
		
		saveStory(Operation.DELETE_BORROW, Status.SUCCESS);
		
		return repository.delete(borrowID);
	}

//SEARCH METHODS-----------------------------------------------------------------------
	public Borrow findByID(int borrowID){
		return repository.findByID(borrowID);
	}
	
	public Borrow findByNumber(long number){
		return repository.findByNumber(number);
	}
	
	public List<Borrow> findAll(){
		return repository.findAll();
	}
	
//	UTILITIES METHODS----------------------------------------------------------------------------------
	private void saveStory(Operation operation, Status status){
		History history = new History(operation, status);
		
		historyService.save(history);
	}
}
