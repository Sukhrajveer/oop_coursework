package taskManagementSystem;

import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import org.junit.jupiter.api.Test;

class TaskManagerTest {
	//Create a test text file and add the task to it
	private void writeTestDataFile()
	{
		try(BufferedWriter writer = new BufferedWriter(new FileWriter("testtasks.txt")))
		{
			writer.write("PersonalTask,1,Task1 , Description 1\n");
			writer.write("WorkTask,2,Task2, Description 2\n");
			writer.write("TeamWorkTask,3,Task3, Description 3, Team 1\n");
			writer.close();
			
		}catch (IOException e) {
			
		
		
	e.printStackTrace();
	}	
		}
	

	@Test
	public void testAddTaskSuccess() {
		TaskManager taskManager = new 
				//Create an object for Personal Task, Work Task and Team Work Task
				TaskManager();
		Tasksystem personalTask = new 
				PersonalTask(1,"Personal Task 1","Description 1");
		Tasksystem workTask = new WorkTask(2,"Work Task 1", "Description 2");
		Tasksystem teamWorkTask = new 
				TeamWorkTask(3,"Teamwork Task 1", "Desxrition 3", "Team A");
		//Personal Task, Work Task and Team Work Task have been added to task manager and is been added successfully
		assertEquals(0,taskManager.GetSize());
		assertTrue(taskManager.addTask(personalTask));
		assertEquals(1,taskManager.GetSize());
		assertTrue(taskManager.addTask(workTask));
		assertEquals(2,taskManager.GetSize());
		assertTrue(taskManager.addTask(teamWorkTask));
		assertEquals(3,taskManager.GetSize());
	}
	@Test
	public void testAddTaskFailure() {
		//Create an object for Personal Task, Work Task and Team Work Task
		TaskManager taskManager = new
				TaskManager();
		Tasksystem personalTask = new 
				PersonalTask(1,"Personal Task 1","Description 1");
		Tasksystem workTask = new WorkTask(2,"Work Task 1", "Description 2");
		Tasksystem teamWorkTask = new 
				TeamWorkTask(3,"Teamwork Task 1", "Description 3", "Team A");
		
		//Personal Task, Work Task and Team Work Task have been added to task manager and is been added successfully or unsucceesfully
		assertTrue(taskManager.addTask(personalTask));
		assertTrue(taskManager.addTask(workTask));
		assertTrue(taskManager.addTask(teamWorkTask));  
		assertFalse(taskManager.addTask(personalTask));
		assertFalse(taskManager.addTask(workTask));
		assertFalse(taskManager.addTask(teamWorkTask));
	}
		
		
		@Test
		public void testRemoveTaskSuccess()
		{
			//Create an object for Personal Task, Work Task and Team Work Task
		TaskManager taskManager = new TaskManager();
			Tasksystem	personalTask = new PersonalTask(1, "Personal Task 1", " Description 1");
				Tasksystem workTask = new WorkTask(2, "Work Task 1", "Description 2");
				Tasksystem teamWorkTask = new TeamWorkTask(3, "Team Work Task 1", "Description 3","Team A");
				// add the three types of tasks.
				assertTrue(taskManager.addTask(personalTask));
				assertTrue(taskManager.addTask(workTask));
				assertTrue(taskManager.addTask(teamWorkTask));
				
				//Personal Task, Work Task and Team Work Task have been added to task manager and is been added successfully
				assertTrue(taskManager.removeTask(1));
			
				//task with id 1 already removed
		}
		@Test
		public void testRemoveTaskFailure()
		{
			TaskManager taskManager = new TaskManager();
			//Create an object for Personal Task, Work Task and Team Work Task
			Tasksystem personalTask = new PersonalTask(1,"Personal Task 1", "Description 1");
			Tasksystem workTask = new WorkTask(2,"Work Task 2", " Description 2");
			Tasksystem teamWorkTask = new TeamWorkTask(3,"Team Work Task 1", "Description 3", "Team A");
			
			
			
			assertTrue(taskManager.addTask(personalTask));
			assertTrue(taskManager.addTask(workTask));
			assertTrue(taskManager.addTask(teamWorkTask));
			assertTrue(taskManager.removeTask(1));
			assertFalse(taskManager.removeTask(1));
			
	}
		@Test
		public void testGetSize()
		{// Call writeTestDataFile
			writeTestDataFile();
			// Create an object for Personal, Work and TeamWorkTask
			TaskManager taskManager = new TaskManager();
			Tasksystem	personalTask = new PersonalTask(1, "Personal Task 1", " Description 1");
				Tasksystem workTask = new WorkTask(2, "Work Task 1", "Description 2");
				Tasksystem teamWorkTask = new TeamWorkTask(3, "Team Work Task 1", "Description 3","Team A");
				// Testing the size of the arraylist and textfile when tasks are added or removed.
				assertEquals(0,taskManager.GetSize());
				
				taskManager.addTask(personalTask);
				assertEquals(1,taskManager.GetSize());
				
				taskManager.addTask(workTask);
				assertEquals(2,taskManager.GetSize());
				
				taskManager.addTask(teamWorkTask);
				assertEquals(3,taskManager.GetSize());
				
				taskManager.removeTask(personalTask.getId());
				assertEquals(2,taskManager.GetSize());
				
				taskManager.removeTask(workTask.getId());
				assertEquals(1,taskManager.GetSize());
				
				taskManager.removeTask(teamWorkTask.getId());
				assertEquals(0,taskManager.GetSize());
				
		}

	}


