package taskManagementSystem;


public class WorkTask extends Tasksystem implements Remindable{
	//constructor
	public WorkTask(int id, String name, String description) {
		super(id, name, description);
	}
	//general textual representation of the work task
	public String getTaskInfo() {
		return "Work Task: " + super.getTaskInfo();
	}

	@Override
	public void remindUser() {
		System.out.println("Reminder: Work task - " + getName());
		
		
	}
}

