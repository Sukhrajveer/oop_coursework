package taskManagementSystem;
//Inherit the properties from tasks thus allowing for high collision
public class PersonalTask extends Tasksystem{
	//Constructor
	public PersonalTask(int id, String name, String description) {
		super(id, name, description);
	}
	//General textual representation of the work task
	public String getTaskInfo() {
		return "Personal Task: " + super.getTaskInfo();
	}

}
