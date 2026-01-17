package repository;

import model.History;

import java.util.ArrayList;
import java.util.List;

public class HistoryRepository {
	private final List<History>historyList = new ArrayList<>();
	
//	----------------------------------------------------------------------------------------------------------------
	public History save (History history){
		historyList.add(history);
		
		return  history;
	}
	
	public List<History> findAll(){
		return historyList;
	}
}
