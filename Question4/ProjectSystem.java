package Question4;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;

public class ProjectSystem {

    private HashMap<Integer, Project> projects = new HashMap<>();
    private HashSet<String> users = new HashSet<>();
    private String currentUser;
    private int nextProjectCode = 1;
    private LocalDate fixedDate;

    public void registerUser(String username) {
        users.add(username);
    }

    public void login(String username) {
        if (users.contains(username)) {
            currentUser = username;
        } else {
            currentUser = null;
        }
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
}