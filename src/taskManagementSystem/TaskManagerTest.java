package taskManagementSystem;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TaskManagerTest {

	

	@Test
	public void testAddTaskSuccess() {
		TaskManager taskManager = new
				TaskManager();
		Tasksystem personalTask = new 
				PersonalTask(1,"Personal Task 1","Description 1");
		Tasksystem workTask = new WorkTask(2,"Work Task 1", "Description 2");
		Tasksystem teamWorkTask = new 
				TeamWorkTask(3,"Teamwork Task 1", "Desxrition 3", "Team A");
		
		assertTrue(taskManager.addTask(personalTask));
		assertTrue(taskManager.addTask(workTask));
		assertTrue(taskManager.addTask(teamWorkTask));
	}
	@Test
	public void testAddTaskFailure() {
		TaskManager taskManager = new
				TaskManager();
		Tasksystem personalTask = new 
				PersonalTask(1,"Personal Task 1","Description 1");
		Tasksystem workTask = new WorkTask(2,"Work Task 1", "Description 2");
		Tasksystem teamWorkTask = new 
				TeamWorkTask(3,"Teamwork Task 1", "Desxrition 3", "Team A");
		
		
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
		TaskManager taskManager = new TaskManager();
			Tasksystem	personalTask = new PersonalTask(1, "Personal Task 1", " Description 1");
				Tasksystem workTask = new WorkTask(2, "Work Task 1", "Description 2");
				Tasksystem teamWorkTask = new TeamWorkTask(3, "Team Work Task 1", "Description 3","Team A");
				
				assertTrue(taskManager.addTask(personalTask));
				assertTrue(taskManager.addTask(workTask));
				assertTrue(taskManager.addTask(teamWorkTask));
				
				assertTrue(taskManager.removeTask(1));
			
				//task with id 1 already removed
		}
		@Test
		public void testRemoveTaskFailure()
		{
			TaskManager taskManager = new TaskManager();
			Tasksystem personalTask = new PersonalTask(1,"Personal Task 1", "Description 1");
			Tasksystem workTask = new WorkTask(2,"Work Task 2", " Description 2");
			Tasksystem teamWorkTask = new TeamWorkTask(3,"Team Work Task 1", "Description 3", "Team A");
			
			
			
			assertTrue(taskManager.addTask(personalTask));
			assertTrue(taskManager.addTask(workTask));
			assertTrue(taskManager.addTask(teamWorkTask));
			assertTrue(taskManager.removeTask(1));
			assertFalse(taskManager.removeTask(1));
			
	}

	}


