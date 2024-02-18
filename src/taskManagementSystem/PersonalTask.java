package taskManagementSystem;

public class PersonalTask extends Tasksystem{
	//constructor
	public PersonalTask(int id, String name, String description) {
		super(id, name, description);
	}
	//general textual representation of the work task
	public String getTaskInfo() {
		return "Personal Task: " + super.getTaskInfo();
	}

}
