package taskManagementSystem;

public class TeamWorkTask extends WorkTask implements Remindable{
	private static String teamName;
	//constructor with additional team name field
	public TeamWorkTask(int id, String name, String description, String teamName) {
		super(id,name,description);
		this.teamName = teamName;
	}
	//generate textual representation of team work task
	
	public String getTaskInfo() {
		return "Teamwork Task:" + super.getTaskInfo() + " , Team Name: " + teamName;
	}
		@Override
		public void remindUser() {
			System.out.println("Reminder: Teamwork task - " + getName() + " for team " + getTeamName());
		}

		public static String getTeamName() {
			return teamName;
			
		}
	
	

}


