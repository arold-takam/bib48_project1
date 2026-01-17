package service;

import model.History;
import model.Return;
import myEnum.Operation;
import myEnum.Status;
import repository.HistoryRepository;
import repository.ReturnRepository;

import java.util.List;

public class ReturnService {
	private final ReturnRepository repository;
	private final HistoryRepository historyRepository;
	
	public ReturnService(ReturnRepository repository, HistoryRepository historyRepository) {
		this.repository = repository;
		this.historyRepository = historyRepository;
	}
	
//	------------------------------------------------------------------------------------------------------------------------------------
	public Return save(Return ret){
		if (ret == null){
			saveStory(Operation.RETURN_BOOK, Status.FAIL);
			
			throw new IllegalArgumentException("This return is invalid, try again.");
		}
		if (!ret.getBorrow().getBook().isBorrowed()){
			saveStory(Operation.RETURN_BOOK, Status.FAIL);
			
			throw new IllegalArgumentException("This book is already returned.");
		}
		
		Return existingReturn = repository.findByNumber(ret.getNumber());
		if (existingReturn != null && ret.getId() != existingReturn.getId()){
			saveStory(Operation.RETURN_BOOK, Status.FAIL);
			
			throw new IllegalArgumentException("This number is already taken: "+existingReturn.getNumber());
		}
		
		ret.getBorrow().getBook().setBorrowed(false);
		
		saveStory(Operation.RETURN_BOOK, Status.SUCCESS);
		
		return repository.save(ret);
	}
	
	public Return update(Return newReturn){
		if (newReturn == null){
			saveStory(Operation.UPDATE_RETURN, Status.FAIL);
			
			throw new IllegalArgumentException("This return is invalid, try again.");
		}
		
		Return existingReturn = repository.findByNumber(newReturn.getNumber());
		if (newReturn.getId() != existingReturn.getId()){
			saveStory(Operation.UPDATE_RETURN, Status.FAIL);
			
			throw new IllegalArgumentException("This number is already taken: "+existingReturn.getNumber());
		}
		
		saveStory(Operation.UPDATE_RETURN, Status.SUCCESS);
		
		return repository.update(newReturn);
	}
	
//	SEARCH METHODS------------------------------------------------------------------------------------
	public Return findByID(int returnID){
		return repository.findByID(returnID);
	}
	
	public Return findByNumber(int number){
		return repository.findByNumber(number);
	}
	
	public List<Return> findAll(){
		return repository.findAll();
	}
	
//	UTILITIES METHODS----------------------------------------------------------------------------------
	private void saveStory(Operation operation, Status status){
		History history = new History(operation, status);
		
		historyRepository.save(history);
	}
}
