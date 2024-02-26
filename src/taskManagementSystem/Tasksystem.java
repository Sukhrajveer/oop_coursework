package taskManagementSystem;
import java.util.List;
abstract public class Tasksystem {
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
// getter to return id 
public int getId() {
	return id; 
}
//getter to return name
public String getName() {
	return name;
}
//getter to return description
public String description() {
	return description;
	

}
//getter to return name, task, id and description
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



