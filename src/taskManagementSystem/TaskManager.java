package taskManagementSystem;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager extends ArrayList<Tasksystem> {
	private static final String FILE_NAME = "this.txt";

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
		for(Tasksystem task: this) {//check if task id and entered user matches the task id in the address
			if (task.getId() == taskId) {
				return
						super.remove(task); //task removed successfully
		}
	}
		return false;//task with given id not found
	}
		public void printAlltaskreminder() {
			System.out.println("All current tasks:");
			for (Tasksystem task : this ) {
				System.out.println(task.getTaskInfo());
				if (task instanceof Remindable) {
					((Remindable)task).remindUser();//Print out reminders
				}
			}
		}
		public int GetSize()
		{//return the size of the arraylist
			return this.size();
		}

public void loadTaskFromFile() {
	this.clear();//clear existing task before loading new file
	try (Scanner scanner = new Scanner(new FileReader("task.txt"))) {
		while
			(scanner.hasNextLine()) {
			String line =
					scanner.nextLine();
			Scanner lineScan =
					new Scanner(line);
			String tasks =
					lineScan.next();
			int id =
					lineScan.nextInt();
			String name =
					lineScan.next();
			String description =
					lineScan.next();
			Tasksystem task = null;
			if 
			(tasks.equals("Personal Task")) {
				task = new 
						PersonalTask(id,name,description); 
				}else if 
			(tasks.equals("WorkTask")) {
					task = new
							WorkTask(id,name,description);
				}else if
			(tasks.equals("TeamWorkTask")) {
					String teamName =
							lineScan.next();
					task = new
							TeamWorkTask(id,name,description,teamName);
				} else {
					
					System.err.println("Invalid task type: " + tasks);
				}
					this.add(task);
					lineScan.close();
		}
	} catch (FileNotFoundException e) {
		System.err.println("Tasks file not found: " + e.getMessage());
	}
}		
	public void saveTaskToFile() {
		//Create a text file
						try (BufferedWriter writer = new BufferedWriter(new
								FileWriter(FILE_NAME))) {
							for ( Tasksystem task : this) {
								//if the task is personal
								if (task instanceof PersonalTask) {
									writer.write("Personal Task," + task.getId() + 
											"," + task.getName() + "," + task.description() + "/n" );
								}else if (task instanceof WorkTask) {
									//if the task is work task
									writer.write("WorkTask," + task.getId() + 
											"," + task.getName() + "," + task.description() + "/n" );
					}else if (task instanceof TeamWorkTask) {
						TeamWorkTask teamWorkTask = (TeamWorkTask) task;
						
						writer.write("TeamWorkTask," + task.getId() + 
								"," + task.getName() + "," + task.description() + "," + 
								TeamWorkTask.getTeamName() + "/n" );
					}
								writer.close();
							}
							
						}catch (IOException e) {
							System.err.println("Error saving task to file: " + e.getMessage());
			
						
				
			}
						
						
		}
	
}
		
	






















