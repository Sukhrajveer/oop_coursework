package taskManagementSystem;
import java.util.List;
public class Tasksystem {
private int id;
private String name;
private String description;

//Constructor with mandatory fields
public Tasksystem(int id, String name) {
	this.id= id;
	this.name= name;
}
// constructor with all fields
public Tasksystem(int id, String name, String description ) {
	this.id = id ;
	this.name = name;
	this.description= description;
	
	
}

public Tasksystem() {
	// TODO Auto-generated constructor stub
}
// getter
public int getId() {
	return id; 
}

public String getName() {
	return name;
}
public String description() {
	return description;
	

}
public String getTaskInfo() { return "Task Id: " + id + "Name: " + name + ", Description" + 
(description !=null ? description : "None");
		
}
// textual representation 
public List<Tasksystem> getAllTasks() {
	// TODO Auto-generated method stub
	return null;
}
public boolean isEmpty() {
	// TODO Auto-generated method stub
	return false;
}
public boolean removeTask(int taskid) {
	// TODO Auto-generated method stub
	return false;
}
public static boolean addTask(Tasksystem newTasksystem) {
	// TODO Auto-generated method stub
	return false;
}




}



