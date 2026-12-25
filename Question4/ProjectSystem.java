package Question4;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;

public class ProjectSystem {

    private HashMap<Integer, Project> projects = new HashMap<>();
    private HashSet<String> users = new HashSet<>();
    private String currentUser;
    private int nextProjectCode = 1;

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

    private boolean isEmpty(String value) {
        return value == null || value.isBlank();
    }

    public int addProject(String name, String description,
                          int hours, String firstName,
                          String lastName, String email,
                          String phone, String organization) {

        if (currentUser == null) {
            return 0;
        }

        if (hours < 200 || hours > 300) {
            return 0;
        }

        if (isEmpty(name) || isEmpty(description)
                || isEmpty(firstName) || isEmpty(lastName)
                || isEmpty(email) || isEmpty(phone)) {
            return 0;
        }

        int code = nextProjectCode++;

        Project project = new Project(code, name, description,
                hours, firstName, lastName, email, phone,
                organization, LocalDate.now());

        projects.put(code, project);

        return code;
    }

    public String getProjectStatus(int code) {
        Project project = projects.get(code);

        if (project == null) {
            return null;
        }

        return project.getStatus();
    }
}