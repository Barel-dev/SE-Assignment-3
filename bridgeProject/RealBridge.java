package bridgeProject;

import Question4.ProjectSystem;
import acptTests.auxiliary.DBRegisteredProjectInfo;
import acptTests.auxiliary.DBSuggestedProjectInfo;
import java.util.HashMap;

public class RealBridge implements BridgeProject {

    private final ProjectSystem system = new ProjectSystem();
    private final HashMap<String, String> users = new HashMap<>();
    private final HashMap<String, String> studentIds = new HashMap<>();
    private final HashMap<String, String> students = new HashMap<>();
    private boolean approveOnCreation;

    public void setStudentId(String user, String id) {
        studentIds.put(user, id);
    }

    public void setApproveOnCreation(boolean approve) {
        approveOnCreation = approve;
    }

    private boolean validDetails(String user, String password) {
        return user != null && !user.isBlank()
                && password != null && !password.isBlank();
    }

    @Override
    public void registerNewTechnicalAdviser(String user, String password) {
        if (validDetails(user, password)) {
            users.put(user, password);
            system.registerUser(user);
        }
    }

    @Override
    public void addNewStudent(String user, String password) {
        if (!validDetails(user, password)) {
            return;
        }

        String id = studentIds.get(user);
        if (id != null && !id.isBlank()) {
            students.put(user, password);
            system.registerStudent(id);
        }
    }

    @Override
    public int addNewProject(String user, String pass, DBSuggestedProjectInfo project) {
        if (project == null || pass == null || !pass.equals(users.get(user))) {
            return 0;
        }

        system.login(user);
        int code = system.addProject(project.projectName, project.description,
                project.numberOfHours, project.firstName, project.lastName,
                project.email, project.phone, project.organization);

        if (code > 0 && approveOnCreation) {
            system.approveProject(code, null);
        }
        return code;
    }

    @Override
    public int registerToProject(String user, String pass, DBRegisteredProjectInfo project) {
        if (project == null || project.studentList == null
                || pass == null || !pass.equals(students.get(user))) {
            return 0;
        }

        system.login(studentIds.get(user));
        String[] team = project.studentList.toArray(new String[0]);
        return system.registerForProject(project.projectId, team,
                project.academicAdviser).getAccessCode();
    }
}
