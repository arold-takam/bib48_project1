package service;

import model.History;
import repository.HistoryRepository;
import java.util.List;

public class HistoryService {
	private final HistoryRepository repository;
	
	public HistoryService(HistoryRepository repository) {
		this.repository = repository;
	}
	
//	----------------------------------------------------------------------------------------------------------------------
	public History save(History history){
		if (history == null){
			throw new IllegalArgumentException("This history is invalid.");
		}
		
		return repository.save(history);
	}
	
	public List<History> findAll(){
		return repository.findAll();
	}
}
