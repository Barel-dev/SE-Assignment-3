package Question4;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;

public class ProjectSystem {

    private HashMap<Integer, Project> projects = new HashMap<>();
    private HashSet<String> users = new HashSet<>();
    private HashSet<String> students = new HashSet<>();
    private String currentUser;
    private int nextProjectCode = 1;
    private int nextAccessCode = 1;
    private LocalDate fixedDate;

    public void registerUser(String username) {
        if (!isEmpty(username)) {
            users.add(username);
        }
    }

    public void registerStudent(String id) {
        if (!isEmpty(id)) {
            registerUser(id);
            students.add(id);
        }
    }

    public void login(String username) {
        currentUser = users.contains(username) ? username : null;
    }

    public void setCurrentDate(LocalDate date) {
        fixedDate = date;
    }

    private boolean isEmpty(String value) {
        return value == null || value.isBlank();
    }

    private boolean nameExists(String name, int year) {
        for (Project project : projects.values()) {
            if (project.getName().equals(name)
                    && project.getCreationDate().getYear() == year) {
                return true;
            }
        }
        return false;
    }

    public int addProject(String name, String description,
                          int hours, String firstName,
                          String lastName, String email,
                          String phone, String organization) {

        if (currentUser == null || hours < 200 || hours > 300) {
            return 0;
        }

        if (isEmpty(name) || isEmpty(description)
                || isEmpty(firstName) || isEmpty(lastName)
                || isEmpty(email) || isEmpty(phone)) {
            return 0;
        }

        LocalDate date = fixedDate == null ? LocalDate.now() : fixedDate;
        name = name.strip();

        if (nameExists(name, date.getYear())) {
            return 0;
        }

        int code = nextProjectCode++;
        Project project = new Project(code, name, description,
                hours, firstName, lastName, email, phone,
                organization, date);
        projects.put(code, project);
        return code;
    }

    public Project getProject(int code) {
        return projects.get(code);
    }

    public String getProjectStatus(int code) {
        Project project = projects.get(code);
        return project == null ? null : project.getStatus();
    }

    public LocalDate getCreationDate(int code) {
        Project project = projects.get(code);
        return project == null ? null : project.getCreationDate();
    }

    public int getProjectCount() {
        return projects.size();
    }

    // A project can be approved before a supervisor is assigned.
    public boolean approveProject(int code, String supervisor) {
        Project project = projects.get(code);
        if (project == null || !"בבדיקה".equals(project.getStatus())) {
            return false;
        }
        project.approve(isEmpty(supervisor) ? null : supervisor);
        return true;
    }

    public boolean rejectProject(int code) {
        Project project = projects.get(code);
        if (project == null || !"בבדיקה".equals(project.getStatus())) {
            return false;
        }
        project.reject();
        return true;
    }

    public RegistrationResult registerForProject(int code, String[] team, String supervisor) {
        if (!students.contains(currentUser)) {
            return RegistrationResult.failure("יש להזדהות כסטודנט רשום");
        }

        Project project = projects.get(code);
        if (project == null) {
            return RegistrationResult.failure("הפרויקט אינו קיים");
        }
        if (project.getTeam().length != 0) {
            return RegistrationResult.failure("כבר נרשם צוות לפרויקט");
        }
        if (!"מאושר".equals(project.getStatus())) {
            return RegistrationResult.failure("הפרויקט אינו מאושר");
        }

        if (team == null || team.length != 2) {
            return RegistrationResult.failure("יש לרשום בדיוק שני סטודנטים");
        }
        if (!students.contains(team[0]) || !students.contains(team[1])) {
            return RegistrationResult.failure("שני חברי הצוות חייבים להיות סטודנטים רשומים");
        }
        if (team[0].equals(team[1])) {
            return RegistrationResult.failure("מספרי תעודות הזהות חייבים להיות שונים");
        }
        if (!currentUser.equals(team[0]) && !currentUser.equals(team[1])) {
            return RegistrationResult.failure("הסטודנט המבצע את הרישום חייב להיכלל בצוות");
        }
        if (isEmpty(supervisor)) {
            return RegistrationResult.failure("חובה להזין שם מנחה");
        }
        if (project.getSupervisor() != null && !project.getSupervisor().equals(supervisor)) {
            return RegistrationResult.failure("לא ניתן להחליף את המנחה ששויך לפרויקט");
        }

        // Update the project only after all checks have passed.
        project.registerTeam(team, supervisor);
        return RegistrationResult.success(nextAccessCode++);
    }
}
