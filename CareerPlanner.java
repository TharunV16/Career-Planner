
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class CareerPlanner {
    private ArrayList<Goal> goals;
    private ArrayList<Skill> skills;
    private Scanner scanner;
    private String personalName;
    private String personalEmail;
    private String personalPhone;

    public CareerPlanner() {
        goals = new ArrayList<>();
        skills = new ArrayList<>();
        scanner = new Scanner(System.in);
        personalName = "";
        personalEmail = "";
        personalPhone = "";
    }

    public void run() {
        System.out.println("Career Planner & Resume Builder");
        System.out.println("==============================");
        while (true) {
            displayMenu();
            int choice = getUserChoice();
            switch (choice) {
                case 1:
                    setPersonalInfo();
                    break;
                case 2:
                    addGoal();
                    break;
                case 3:
                    addSkill();
                    break;
                case 4:
                    viewGoals();
                    break;
                case 5:
                    viewSkills();
                    break;
                case 6:
                    updateGoal();
                    break;
                case 7:
                    updateSkill();
                    break;
                case 8:
                    deleteGoal();
                    break;
                case 9:
                    deleteSkill();
                    break;
                case 10:
                    saveToFile();
                    break;
                case 11:
                    loadFromFile();
                    break;
                case 12:
                    generateResume();
                    break;
                case 13:
                    generateCareerReport();
                    break;
                case 14:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n1. Set Personal Information");
        System.out.println("2. Add Goal");
        System.out.println("3. Add Skill");
        System.out.println("4. View Goals");
        System.out.println("5. View Skills");
        System.out.println("6. Update Goal");
        System.out.println("7. Update Skill");
        System.out.println("8. Delete Goal");
        System.out.println("9. Delete Skill");
        System.out.println("10. Save to File");
        System.out.println("11. Load from File");
        System.out.println("12. Generate Resume");
        System.out.println("13. Generate Career Report");
        System.out.println("14. Exit");
        System.out.print("Enter your choice: ");
    }

    private int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void setPersonalInfo() {
        System.out.print("Enter your name: ");
        personalName = scanner.nextLine();
        if (personalName.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        System.out.print("Enter your email: ");
        personalEmail = scanner.nextLine();
        if (personalEmail.trim().isEmpty() || !personalEmail.contains("@")) {
            System.out.println("Invalid email format.");
            return;
        }
        System.out.print("Enter your phone: ");
        personalPhone = scanner.nextLine();
        if (personalPhone.trim().isEmpty()) {
            System.out.println("Phone cannot be empty.");
            return;
        }
        System.out.println("Personal information set successfully!");
    }

    private void addGoal() {
        System.out.print("Enter goal description: ");
        String description = scanner.nextLine();
        if (description.trim().isEmpty()) {
            System.out.println("Description cannot be empty.");
            return;
        }
        System.out.print("Enter deadline (YYYY-MM-DD): ");
        String deadlineStr = scanner.nextLine();
        LocalDate deadline;
        try {
            deadline = LocalDate.parse(deadlineStr, DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Use YYYY-MM-DD.");
            return;
        }
        System.out.print("Enter status (Not Started/In Progress/Completed): ");
        String status = scanner.nextLine();
        if (!status.equals("Not Started") && !status.equals("In Progress") && !status.equals("Completed")) {
            System.out.println("Invalid status. Use: Not Started, In Progress, or Completed.");
            return;
        }
        System.out.print("Enter progress (0-100): ");
        int progress;
        try {
            progress = Integer.parseInt(scanner.nextLine());
            if (progress < 0 || progress > 100) {
                System.out.println("Progress must be between 0 and 100.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid progress value.");
            return;
        }
        goals.add(new Goal(description, deadline, status, progress));
        System.out.println("Goal added successfully!");
    }

    private void addSkill() {
        System.out.print("Enter skill name: ");
        String name = scanner.nextLine();
        if (name.trim().isEmpty()) {
            System.out.println("Skill name cannot be empty.");
            return;
        }
        System.out.print("Enter proficiency level (Beginner/Intermediate/Advanced/Expert): ");
        String level = scanner.nextLine();
        if (!level.equals("Beginner") && !level.equals("Intermediate") && !level.equals("Advanced") && !level.equals("Expert")) {
            System.out.println("Invalid level. Use: Beginner, Intermediate, Advanced, or Expert.");
            return;
        }
        System.out.print("Enter evidence/examples: ");
        String evidence = scanner.nextLine();
        System.out.print("Enter usage context: ");
        String context = scanner.nextLine();
        skills.add(new Skill(name, level, evidence, context));
        System.out.println("Skill added successfully!");
    }

    private void viewGoals() {
        if (goals.isEmpty()) {
            System.out.println("No goals found.");
            return;
        }
        System.out.println("\nGoals:");
        for (int i = 0; i < goals.size(); i++) {
            System.out.println((i + 1) + ". " + goals.get(i).toDisplayString());
        }
    }

    private void viewSkills() {
        if (skills.isEmpty()) {
            System.out.println("No skills found.");
            return;
        }
        System.out.println("\nSkills:");
        for (int i = 0; i < skills.size(); i++) {
            System.out.println((i + 1) + ". " + skills.get(i).toDisplayString());
        }
    }

    private void updateGoal() {
        if (goals.isEmpty()) {
            System.out.println("No goals to update.");
            return;
        }
        viewGoals();
        System.out.print("Enter goal number to update: ");
        try {
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            if (index < 0 || index >= goals.size()) {
                System.out.println("Invalid goal number.");
                return;
            }
            Goal goal = goals.get(index);
            System.out.print("Enter new progress (0-100) [current: " + goal.getProgress() + "]: ");
            String progressStr = scanner.nextLine();
            if (!progressStr.trim().isEmpty()) {
                int progress = Integer.parseInt(progressStr);
                if (progress >= 0 && progress <= 100) {
                    goal.setProgress(progress);
                    if (progress == 100) {
                        goal.setStatus("Completed");
                    } else if (progress > 0) {
                        goal.setStatus("In Progress");
                    }
                    System.out.println("Goal updated successfully!");
                } else {
                    System.out.println("Progress must be between 0 and 100.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private void updateSkill() {
        if (skills.isEmpty()) {
            System.out.println("No skills to update.");
            return;
        }
        viewSkills();
        System.out.print("Enter skill number to update: ");
        try {
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            if (index < 0 || index >= skills.size()) {
                System.out.println("Invalid skill number.");
                return;
            }
            Skill skill = skills.get(index);
            System.out.print("Enter new proficiency level [current: " + skill.getProficiencyLevel() + "]: ");
            String level = scanner.nextLine();
            if (!level.trim().isEmpty()) {
                if (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced") || level.equals("Expert")) {
                    skill.setProficiencyLevel(level);
                    System.out.println("Skill updated successfully!");
                } else {
                    System.out.println("Invalid level.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private void deleteGoal() {
        if (goals.isEmpty()) {
            System.out.println("No goals to delete.");
            return;
        }
        viewGoals();
        System.out.print("Enter goal number to delete: ");
        try {
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            if (index < 0 || index >= goals.size()) {
                System.out.println("Invalid goal number.");
                return;
            }
            goals.remove(index);
            System.out.println("Goal deleted successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private void deleteSkill() {
        if (skills.isEmpty()) {
            System.out.println("No skills to delete.");
            return;
        }
        viewSkills();
        System.out.print("Enter skill number to delete: ");
        try {
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            if (index < 0 || index >= skills.size()) {
                System.out.println("Invalid skill number.");
                return;
            }
            skills.remove(index);
            System.out.println("Skill deleted successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private void saveToFile() {
        try {
            FileWriter writer = new FileWriter("career_plan.txt");
            writer.write("PERSONAL_INFO\n");
            writer.write(personalName + "|" + personalEmail + "|" + personalPhone + "\n");
            writer.write("GOALS\n");
            for (Goal goal : goals) {
                writer.write(goal.toString() + "\n");
            }
            writer.write("SKILLS\n");
            for (Skill skill : skills) {
                writer.write(skill.toString() + "\n");
            }
            writer.close();
            System.out.println("Data saved to career_plan.txt successfully!");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("career_plan.txt"));
            String line;
            String section = "";
            goals.clear();
            skills.clear();
            while ((line = reader.readLine()) != null) {
                if (line.equals("PERSONAL_INFO") || line.equals("GOALS") || line.equals("SKILLS")) {
                    section = line;
                    continue;
                }
                if (section.equals("PERSONAL_INFO")) {
                    String[] parts = line.split("\\|", -1);
                    if (parts.length >= 3) {
                        personalName = parts[0];
                        personalEmail = parts[1];
                        personalPhone = parts[2];
                    }
                } else if (section.equals("GOALS")) {
                    String[] parts = line.split("\\|", -1);
                    if (parts.length >= 4) {
                        LocalDate deadline = LocalDate.parse(parts[1]);
                        int progress = Integer.parseInt(parts[3]);
                        goals.add(new Goal(parts[0], deadline, parts[2], progress));
                    }
                } else if (section.equals("SKILLS")) {
                    String[] parts = line.split("\\|", -1);
                    if (parts.length >= 4) {
                        skills.add(new Skill(parts[0], parts[1], parts[2], parts[3]));
                    }
                }
            }
            reader.close();
            System.out.println("Data loaded from career_plan.txt successfully!");
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error parsing file: " + e.getMessage());
        }
    }

    private void generateResume() {
        StringBuilder resume = new StringBuilder();
        resume.append("RESUME\n");
        resume.append("======\n\n");
        resume.append("Personal Information:\n");
        resume.append("Name: ").append(personalName).append("\n");
        resume.append("Email: ").append(personalEmail).append("\n");
        resume.append("Phone: ").append(personalPhone).append("\n\n");
        resume.append("Career Goals:\n");
        if (goals.isEmpty()) {
            resume.append("No goals defined.\n");
        } else {
            for (Goal goal : goals) {
                resume.append("- ").append(goal.getDescription()).append(" (").append(goal.getStatus()).append(")\n");
            }
        }
        resume.append("\nSkills:\n");
        if (skills.isEmpty()) {
            resume.append("No skills defined.\n");
        } else {
            for (Skill skill : skills) {
                resume.append("- ").append(skill.getName()).append(" (").append(skill.getProficiencyLevel()).append(")\n");
            }
        }
        System.out.println("\n" + resume.toString());
        try {
            FileWriter writer = new FileWriter("resume.txt");
            writer.write(resume.toString());
            writer.close();
            System.out.println("Resume saved to resume.txt successfully!");
        } catch (IOException e) {
            System.out.println("Error saving resume: " + e.getMessage());
        }
    }

    private void generateCareerReport() {
        StringBuilder report = new StringBuilder();
        report.append("CAREER PROGRESS REPORT\n");
        report.append("=====================\n\n");
        report.append("Goals Summary:\n");
        int completedGoals = 0;
        int totalProgress = 0;
        if (goals.isEmpty()) {
            report.append("No goals defined.\n");
        } else {
            for (Goal goal : goals) {
                report.append("- ").append(goal.toDisplayString()).append("\n");
                if (goal.getStatus().equals("Completed")) {
                    completedGoals++;
                }
                totalProgress += goal.getProgress();
            }
            report.append("\nGoals Statistics:\n");
            report.append("Total Goals: ").append(goals.size()).append("\n");
            report.append("Completed Goals: ").append(completedGoals).append("\n");
            report.append("Average Progress: ").append(totalProgress / goals.size()).append("%\n");
        }
        report.append("\nSkills Summary:\n");
        if (skills.isEmpty()) {
            report.append("No skills defined.\n");
        } else {
            for (Skill skill : skills) {
                report.append("- ").append(skill.toDisplayString()).append("\n");
            }
        }
        System.out.println("\n" + report.toString());
        try {
            FileWriter writer = new FileWriter("career_report.txt");
            writer.write(report.toString());
            writer.close();
            System.out.println("Career report saved to career_report.txt successfully!");
        } catch (IOException e) {
            System.out.println("Error saving report: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        CareerPlanner planner = new CareerPlanner();
        planner.run();
    }
}
