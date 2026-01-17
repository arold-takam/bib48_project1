package controller;

import model.Return;
import service.ReturnService;

import java.util.List;

public class ReturnController {
	private final ReturnService service;
	
	public ReturnController(ReturnService service) {
		this.service = service;
	}
	
//	----------------------------------------------------------------------------------------------------------------------------
	public Return save(Return ret){
		try {
			return service.save(ret);
		}catch (IllegalArgumentException e){
			System.err.println(e.getMessage());
		}
		
		return null;
	}
	
	public Return update(Return newReturn){
		try {
			return service.update(newReturn);
		}catch (IllegalArgumentException e){
			System.err.println(e.getMessage());
		}
		
		return null;
	}
	
//	SEARCH METHODS------------------------------------------------------------------------------------
	public Return findByID(int returnID){
		return service.findByID(returnID);
	}
	
	public Return findByNumber(int number){
		return service.findByNumber(number);
	}
	
	public List<Return> findAll(){
		return service.findAll();
	}
}
