package storage;

import models.Task;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.*;

public class FileStorage {

	private static final File TASKS = new File("tasks.txt");
	
	//A list to enter all the tasks
	public static List<Task>load(){
		List<Task> out = new ArrayList<>();
		
		if(!TASKS.exists()) return out;
		
		try(BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(TASKS), StandardCharsets.UTF_8))){
			String line;
			while((line=br.readLine())!=null){
				if(line.startsWith("#") || line.isBlank()) continue;
				
				String[] p = line.split("\\|", -1);
				String id=p[0], title=p[1], notes=p[2];
				LocalDate due = p[3].isEmpty()? null : LocalDate.parse(p[3]);
				boolean completed = Boolean.parseBoolean(p[4]);
				int seconds = p[5].isEmpty()?0:Integer.parseInt(p[5]);
				out.add(new Task(id,title,notes,due,completed,seconds));
				
		}
	}catch(Exception e ) 
		{
			e.printStackTrace();
		}
		
	return out;
}
//Save the tasks void
public static void save (List<Task> tasks) {
	try(PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(TASKS), StandardCharsets.UTF_8))){
		pw.println("# id|title|notes|dueDate|completed|secondsRemaining");
		for(Task t: tasks){
		String due = (t.getDueDate()==null? "" : t.getDueDate().toString());
		pw.printf(Locale.ROOT, "%s|%s|%s|%s|%s|%d%n",
		t.getId(), esc(t.getTitle()), esc(t.getNotes()==null?"":t.getNotes()),
		due, String.valueOf(t.isCompleted()), t.getSecondsRemaining());
		}
		}
	catch(Exception e)
	{
		e.printStackTrace();
	}
}

private static String esc(String s) {
	return s==null?  "" : s.replace("|","/");
}


}



