package taskManagementSystem;
//Inherits the properties and data fields from work task and impliments remindable in order to return reminders this ensures high cohesion
public class TeamWorkTask extends WorkTask implements Remindable{
	private static String teamName;
	//Constructor with additional team name field
	public TeamWorkTask(int id, String name, String description, String teamName) {
		super(id,name,description);
		this.teamName = teamName;
	}
	//Generate textual representation of team work task
	
	public String getTaskInfo() {
		return "Teamwork Task:" + super.getTaskInfo() + " , Team Name: " + teamName;
	}
	//Reminder for teamWorkTask
		@Override
		public void remindUser() {
			System.out.println("Reminder: Teamwork task - " + getName() + " for team " + getTeamName());
		}
//Getter to return TeamName
		public static String getTeamName() {
			return teamName;
			
		}
	
	

}


