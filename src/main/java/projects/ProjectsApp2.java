package projects;

import java.math.BigDecimal;
import java.util.*;

import projects.entity.Project;
import projects.exception.DbException;
import projects.service.ProjectService;

public class ProjectsApp2 {
	
	private ProjectService projectService = new ProjectService();
	// @formatter:off
	private List<String> operations = List.of(
			"1) Add project",
			"2) List Projects"
	);
	// @formatter:on 
	private Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
		new ProjectsApp2().processUserInput();
	}
	
	public boolean exitMenu() {
		System.out.println("Application closed");
		return true;
	}
	
	private BigDecimal getDecimalInput(String prompt) {
		System.out.println(prompt + ": ");
		
		String input = getStringInput(prompt);
		
		if(Objects.isNull(input)) {
			return null;
		}
		
		try {
			return new BigDecimal(input).setScale(2);
		} catch(NumberFormatException e) {
			throw new DbException(input + " is not a valid decimal number");
		}
		
	}
	private void createProject() {
		String projectName = this.getStringInput("Enter the project named");
		BigDecimal estimatedHours = this.getDecimalInput("Enter the estimated hours");
		BigDecimal actualHours = this.getDecimalInput("Enter the actual hours");
		Integer difficulty = this.getIntInput("Enter the project difficulty (1-5)");
		String notes = getStringInput("Enter the project notes");
		
		Project project = new Project();
		project.setProjectName(projectName);
		project.setEstimatedHours(estimatedHours);
		project.setActualHours(actualHours);
		project.setDifficulty(difficulty);
		project.setNotes(notes);
		
		Project dbProject = projectService.addProject(project);
		System.out.println("You have successfully created project " + dbProject);
		
		
	}
	public void processUserInput() {
		boolean done = false;
		
		while(!done) {
			try {
				int selection = getUserSelection();
				
				switch(selection) {
				case -1:
					done = exitMenu();
					break;
				case 1:
					createProject();
					break;
				
				default: 
					System.out.println("\n" + selection + " is not a valid selection. Try again");
				}
				
			} catch(Exception e) {
				System.out.println(e.toString());
			}
		}
	}
	
	private void listProjects() {
		List<Project> projects = projectService.fetchAllProjects();
		
		projects.forEach(project -> System.out.
				println(" " + project.getProjectId() + ": " + project.getProjectName()));
	}

	public void printOperations() {
		System.out.println("\nThese are the available selections. Press enter to quit:");
		
		this.operations.forEach(line -> System.out.println(" " + line));
	}
	public Integer getIntInput(String prompt) {
		   String input = getStringInput(prompt);
		   System.out.println("Input is: " + input);
		    if(Objects.isNull(input)) {
		      return null;
		    }

		    try {
		    		Integer valueOf = Integer.valueOf(input);
		    		System.out.println("Value Of = " + valueOf);
		    		return valueOf;
		    }
		    catch(NumberFormatException e) {
		      throw new DbException(input + " is not a valid number.");
		    }
	}
	
	
	public String getStringInput(String prompt) {
		System.out.println(prompt + ": ");
		String input = scanner.nextLine();
		
		return input.isBlank() ? null : input.trim();
	}
	
	public int getUserSelection() {
		printOperations();
		
		Integer input = getIntInput("Enter a menu selection"); 
		
		return Objects.isNull(input) ? -1 : input;
	}
}
