package projects;

import projects.entity.Project;
import java.util.List;
import java.util.Scanner;
import projects.service.ProjectService;

public class ProjectsApp {

	private final List<String> operations = List.of(
		    "1) Add a project",
		    "2) List projects",
		    "3) Select a project",
		    "4) Update project details",
		    "5) Delete a project"
		);
    private final Scanner scanner = new Scanner(System.in);
    private final ProjectService projectService = new ProjectService();
    
    public static void main(String[] args) {
        new ProjectsApp().processUserSelections();
    }

    public void processUserSelections() {
        boolean done = false;

        while (!done) {
            try {
                int selection = getUserSelection();

                switch (selection) {
                    case -1:
                        done = exitMenu();
                        break;
                    case 1:
                        createProject();
                        break;

                    case 2:
                        listProjects();
                        break;

                    case 3:
                        selectProject();
                        break;

                    case 4:
                        updateProjectDetails();
                        break;

                    case 5:
                        deleteProject();
                        break;
                    default:
                        System.out.println("\n" + selection + " is not a valid selection. Try again.");
                }
            } catch (Exception e) {
                System.out.println(e.toString());
            }
        }
    }

    private int getUserSelection() {
        printOperations();

        Integer input = getIntInput("Enter a menu selection");

        return input == null ? -1 : input;
    }

    private void printOperations() {
        System.out.println("\nThese are the available selections. Press the Enter key to quit:");

        for (String operation : operations) {
            System.out.println("  " + operation);
        }
    }

    private Integer getIntInput(String prompt) {
        String input = getStringInput(prompt);

        if (input == null) {
            return null;
        }

        try {
            return Integer.valueOf(input);
        } catch (NumberFormatException e) {
            throw new RuntimeException(input + " is not a valid number. Try again.");
        }
    }

    private Double getDoubleInput(String prompt) {
        String input = getStringInput(prompt);

        if (input == null) {
            return null;
        }

        try {
            return Double.valueOf(input);
        } catch (NumberFormatException e) {
            throw new RuntimeException(input + " is not a valid decimal number.");
        }
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt + ": ");
        String input = scanner.nextLine();

        return input.isBlank() ? null : input.trim();
    }

    private boolean exitMenu() {
        System.out.println("Exiting the menu.");
        return true;
    }

    private void createProject() {
        String projectName = getStringInput("Enter project name");
        Double estimatedHours = getDoubleInput("Enter estimated hours");
        Double actualHours = getDoubleInput("Enter actual hours");
        Integer difficulty = getIntInput("Enter difficulty (1-5)");
        String notes = getStringInput("Enter notes");

        Project project = new Project();
        project.setProjectName(projectName);
        project.setEstimatedHours(estimatedHours);
        project.setActualHours(actualHours);
        project.setDifficulty(difficulty);
        project.setNotes(notes);

        projectService.addProject(project);

        System.out.println("Project created successfully!");
    }
    private void listProjects() {
        List<Project> projects = projectService.fetchAllProjects();

        for (Project project : projects) {
            System.out.println(project);
        }
    }
    private void selectProject() {
        Integer projectId = getIntInput("Enter project ID");

        if (projectId == null) {
            System.out.println("No project selected.");
            return;
        }

        Project project = projectService.fetchProjectById(projectId);

        if (project == null) {
            System.out.println("Project not found.");
        } else {
            System.out.println(project);
        }
    }
    private void updateProjectDetails() {
        Integer projectId = getIntInput("Enter project ID");

        if (projectId == null) {
            System.out.println("No project selected.");
            return;
        }

        Project project = projectService.fetchProjectById(projectId);

        if (project == null) {
            System.out.println("Project not found.");
            return;
        }

        String projectName = getStringInput("Enter project name");
        Double estimatedHours = getDoubleInput("Enter estimated hours");
        Double actualHours = getDoubleInput("Enter actual hours");
        Integer difficulty = getIntInput("Enter difficulty (1-5)");
        String notes = getStringInput("Enter notes");

        project.setProjectName(projectName);
        project.setEstimatedHours(estimatedHours);
        project.setActualHours(actualHours);
        project.setDifficulty(difficulty);
        project.setNotes(notes);

        projectService.modifyProjectDetails(project);

        System.out.println("Project updated successfully!");
    }

    private void deleteProject() {
        Integer projectId = getIntInput("Enter project ID to delete");

        if (projectId == null) {
            System.out.println("No project selected.");
            return;
        }

        Project project = projectService.fetchProjectById(projectId);

        if (project == null) {
            System.out.println("Project not found.");
            return;
        }

        projectService.deleteProject(projectId);

        System.out.println("Project deleted successfully!");
    }
}