package taskManagementSystem;

import java.util.List;
import java.util.Scanner;

public class Run {

	public static void main(String[] args) {
		
	
	
		Tasksystem Tasksystem = new Tasksystem();
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Welcome to Task Manager!");
		System.out.println("Instructions");
				System.out.println("1. Show all currnt tasks");
				System.out.println("2. Add a new task");
				System.out.println("3. Remove a existing task");
				System.out.println("4. Exit the program");
				
				boolean running = true;
				while(running) {
					System.out.println("Enter you choice: ");
					int choice =
							scanner.nextInt();
					scanner.nextLine();
					//consume new line character
					switch (choice) {
					case 1:
						
						displayTasks(Tasksystem);
						break;
					case 2:
						addTask(scanner,
								Tasksystem);
						break;
					case 3:
						removeTask(scanner, 
								Tasksystem);
						break;
					case 4:
						running= false;
						break;
						default:
							System.out.println("Invalid choice. Please enter a number between 1 and 4.");
					}
				}
				System.out.println("Thank you for using Task Manager!");
	
}



		
		private static void addTask(Scanner scanner, Tasksystem tasksystem) {
		// TODO Auto-generated method stub
		
	}




		static void displayTasks(Tasksystem Tasksystem) {
			List<Tasksystem> Tasks =
					Tasksystem.getAllTasks();
			if (Tasksystem.isEmpty())
			{
				System.out.println("No tasks found.");
			}
			else {
				System.out.println("Current tasks:");
				for (Tasksystem Tasksystem : Tasksystem) {
					System.out.println(Tasksystem);
				}
			}
		}
		private static void addTask1(Scanner scanner, Tasksystem Tasksystem) {
			System.out.println("Enter task id:  ");
			int id = scanner.nextInt();
			//consume new line character
			System.out.println("Enter task name: ");
			String name = 
					scanner.nextLine();
			System.out.println("Enter task description(optional): ");
			String description= scanner.nextLine();
			
			Tasksystem newTasksystem = new Tasksystem(id, name, description);
			boolean added =
					Tasksystem.addTask(newTasksystem);
			if (added)
			{
				System.out.println("Task added succsessfully.");
			} else {
				System.out.println("Failed to add task. Task with the same ID already exists.");
			}
		}
		private static void
		removeTask(Scanner scanner, Tasksystem Tasksystem) {
			System.out.println("Enter ID of the task to remove: ");
			int taskid = scanner.nextInt();
			boolean removed = 
					Tasksystem.removeTask(taskid);
			if(removed) {
				System.out.println("Task removed successfully.");
			} else {
				System.out.println("Failed to remove task. Task with given Id not found.");

	}
}
	}
