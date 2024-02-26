package taskManagementSystem;

import java.util.Scanner;
public class Run {
	public static void main(String[] args)
	{
		TaskManager taskManager = new TaskManager();
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Welcome to Task Manager!");
		System.out.println("Instructions");
		System.out.println("1. Show all current tasks");
		System.out.println("2. Add a new personal task");
		System.out.println("3. Add a new work task");
		System.out.println("4. Add a new teamwork task");
		System.out.println("5. Remove an existing task");
		System.out.println("6. Exit the programme");
		
		int choice = 0 ;
		while (choice != 6) {
			System.out.println("Enter your choice: ");
			choice = scanner.nextInt();
			scanner.nextLine();//Consume new line
			switch (choice) {
			case 1:
				if 
			(taskManager.isEmpty())	 {
					System.out.println("No tasks available.");
				}else {
						System.out.println("All current tasks.");
						for  (Tasksystem task : taskManager) {
							System.out.println(task.getTaskInfo());
						}
					}
				break;
			case 2:
				System.out.println("Enter task ID:");
				int personalID = scanner.nextInt();
				scanner.nextLine();//Consume new line
				System.out.println("Enter task name:");
				String personalName = scanner.nextLine();
				System.out.println("Enter task description (optional): ");
				String personalDescription = scanner.nextLine();
				PersonalTask newPersonalTask = new
						PersonalTask(personalID, personalName, personalDescription);
				if
				(taskManager.addTask(newPersonalTask))
				{
					System.out.println("Personal task added successfully.");
				}else {
					System.out.println("Task with the same Id aleready exists. Personal task not added");
				}
				break;
			case 3:
				System.out.println("Enter task ID: ");
				int workID = scanner.nextInt();
				scanner.nextLine();// Consume new line
				System.out.println("Enter task name: ");
				String workName = scanner.nextLine();
				System.out.println("Enter task description (optional): ");
				String workDescription = scanner.nextLine();
				WorkTask
				newWorkTask = new WorkTask(workID, workName,workDescription);
				if
				(taskManager.addTask(newWorkTask)) {
					System.out.println("Work task added successfulluy.");
				}else {
					System.out.println("Task with the same Id aleready exists. Personal task not added");
					
				}
				break;
			case 4:
				System.out.println("Enter task ID:");
				int teamworkID = scanner.nextInt();
				scanner.nextLine();
				System.out.println("Enter task name: ");
				String teamworkName = scanner.next();
				System.out.println("Enter task description (optional): ");
				String teamworkDescription = scanner.nextLine();
				System.out.println("Enter team name:");
				String teamName = scanner.nextLine();
				TeamWorkTask
				newTeamWorkTask = new TeamWorkTask(teamworkID,teamworkName,teamworkDescription, teamName);
				if
				(taskManager.addTask(newTeamWorkTask)) {
					System.out.println("Teamwork task added successfulluy.");
				} else {
					System.out.println("Task with the same Id aleready exists.Teamwork task not added");
				
				}
				break;
			case 5 :
				System.out.println("Enter task Id to remove:");
				int removeTaskId = scanner.nextInt();
				scanner.nextLine();//consume new line
				if 
				(taskManager.removeTask(removeTaskId)) {
					System.out.println("Task removed successfully.");
				}  else {
				System.out.println("Task with the given ID not found. Nothing removed") ;
				}
				break;
			case 6:
				System.out.println("Exiting the programme. Goodbye!");
				break;
				default:
					System.out.println("Invalid choice. Please choose again.");
			}
		}
				scanner.close();
				taskManager.saveTaskToFile();
	}
				

				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
						
						
				
				
				
				
				
						
				
						
				}
						
						

	

			
		
	
