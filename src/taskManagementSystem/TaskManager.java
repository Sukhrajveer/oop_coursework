package taskManagementSystem;

import java.util.ArrayList;

public class TaskManager extends ArrayList<Tasksystem> {
	//method to add new task
	public boolean addTask(Tasksystem newTask) {
		for (Tasksystem task: this) {
			if(task.getId() ==
					newTask.getId()) {
				return false;//id already exists , task not added
			}
		}
		return super.add(newTask);// task added successfully
		
			}
	//method to remove ad task by id
	public boolean removeTask(int taskId) {
		for(Tasksystem task: this) {
			if (task.getId() == taskId) {
				return
						super.remove(task); //task removed successfully
		}
	}
		return false;//task with given id not found
			
	}
}





