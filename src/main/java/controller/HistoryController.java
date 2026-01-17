package controller;

import model.History;
import service.HistoryService;

import java.util.List;

public class HistoryController {
	private final HistoryService service;
	
	public HistoryController(HistoryService service) {
		this.service = service;
	}
	
//	-----------------------------------------------------------------------------------------------------------------------------
	public List<History> findAll(){
		return service.findAll();
	}
}
