package repository;

import model.Return;

import java.util.ArrayList;
import java.util.List;

public class ReturnRepository {
	private final List<Return> returnList = new ArrayList<>();
	
//	---------------------------------------------------------------------------------------------------------------
	public Return save(Return ret){
		returnList.add(ret);
		
		return  ret;
	}
	
	public Return update(Return newReturn){
		for (Return ret: returnList){
			if (ret.getId() == newReturn.getId()){
				int index = returnList.indexOf(ret);
				
				returnList.set(index, newReturn);
				
				return newReturn;
			}
		}
		
		return null;
	}
	
//	SEARCH METHODS------------------------------------------------------------------------------------
	public Return findByID(int returnID){
		for (Return ret: returnList){
			if (ret.getId() == returnID){
				return ret;
			}
		}
		
		return null;
	}
	
	public Return findByNumber(int number){
		for (Return ret: returnList){
			if (ret.getNumber() == number){
				return ret;
			}
		}
		
		return null;
	}
	
	public List<Return>findAll(){
		return returnList;
	}
}
