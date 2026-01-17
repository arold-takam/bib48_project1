package model;

import myEnum.Operation;
import myEnum.Status;

public class History {
	private static int cpt = 0;
	
	private int id;
	private Operation operation;
	private Status status;
	
	public History() {
		this.id = cpt ++;
	}
	
	public History(Operation operation, Status status) {
		this.operation = operation;
		this.status = status;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public Operation getOperation() {
		return operation;
	}
	
	public void setOperation(Operation operation) {
		this.operation = operation;
	}
	
	public Status getStatus() {
		return status;
	}
	
	public void setStatus(Status status) {
		this.status = status;
	}
	
	@Override
	public String toString() {
		return "History{" + "id=" + id + ", operation=" + operation + ", status=" + status + '}';
	}
}
