package bridgeProject;

import Question4.ProjectSystem;
import acptTests.auxiliary.DBRegisteredProjectInfo;
import acptTests.auxiliary.DBSuggestedProjectInfo;
import java.util.HashMap;

public class RealBridge implements BridgeProject {

    private final ProjectSystem system = new ProjectSystem();
    private final HashMap<String, String> users = new HashMap<>();

    @Override
    public void registerNewTechnicalAdviser(String user, String password) {
        if (user == null || user.isBlank()
                || password == null || password.isBlank()) {
            return;
        }

        users.put(user, password);
        system.registerUser(user);
    }

    @Override
    public int addNewProject(String user, String pass,
            DBSuggestedProjectInfo project) {

        if (project == null || pass == null
                || !pass.equals(users.get(user))) {
            return 0;
        }

        system.login(user);

        return system.addProject(
                project.projectName,
                project.description,
                project.numberOfHours,
                project.firstName,
                project.lastName,
                project.email,
                project.phone,
                project.organization);
    }

    @Override
    public void addNewStudent(String user, String password) {
    }

    @Override
    public int registerToProject(String user, String pass,
            DBRegisteredProjectInfo project) {
        throw new UnsupportedOperationException();
    }
}