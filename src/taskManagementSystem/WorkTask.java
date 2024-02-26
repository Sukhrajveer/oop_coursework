package taskManagementSystem;


public class WorkTask extends Tasksystem implements Remindable{
	//Constructor
	public WorkTask(int id, String name, String description) {
		super(id, name, description);
	}
	//General textual representation of the work task
	public String getTaskInfo() {
		return "Work Task: " + super.getTaskInfo();
	}

	@Override
	public void remindUser() {
		System.out.println("Reminder: Work task - " + getName());
		
		
	}
}

