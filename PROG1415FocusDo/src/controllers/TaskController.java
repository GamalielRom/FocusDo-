package controllers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import models.Task;
import storage.FileStorage;

//My controller for the tasks
public class TaskController {
	private static final TaskController I = new TaskController();
	public static TaskController get(){ return I; }


	//The list for the tasks
	private final List<Task> tasks = new ArrayList<>();


	private TaskController(){ tasks.addAll(FileStorage.load()); }


	public List<Task> list(){ return Collections.unmodifiableList(tasks); }
	public void add(Task t){ tasks.add(t); save(); }
	public void remove(Task t){ tasks.remove(t); save(); }
	public void save(){ FileStorage.save(tasks); }
	public Task getFirstOrNull(){ return tasks.isEmpty()? null : tasks.get(0); }
}
