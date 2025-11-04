package models;

import java.time.LocalDate;
import java.util.UUID;

//Task model
public class Task {
	// Variables
	private final String id;
	private String title;
	private String notes;
	private LocalDate dueDate; //This should be nullable
	private boolean completed;
	private int secondsRemaining;
	
	//Constructors
	public Task(String title) {
		this.id = UUID.randomUUID().toString();
		this.title = title;
		
	}
	public Task(String id, String title, String notes, LocalDate dueDate, boolean completed, int secondsRemaining) {
		this.id = id;
		this.title =  title;
		this.notes = notes;
		this.dueDate = dueDate;
		this.completed = completed;
		this.secondsRemaining = secondsRemaining;
	}
	
	//Get and set
	public String getId(){ return id; }
	public String getTitle(){ return title; }
	public void setTitle(String t){ this.title = t; }
	public String getNotes(){ return notes; }
	public void setNotes(String n){ this.notes = n; }
	public LocalDate getDueDate(){ return dueDate; }
	public void setDueDate(LocalDate d){ this.dueDate = d; }
	public boolean isCompleted(){ return completed; }
	public void setCompleted(boolean c){ this.completed = c; }
	public int getSecondsRemaining(){ return secondsRemaining; }
	public void setSecondsRemaining(int s){ this.secondsRemaining = s; }
}
