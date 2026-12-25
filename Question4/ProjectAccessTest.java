package Question4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProjectAccessTest {

    private int addProject(ProjectSystem system, String name) {
        return system.addProject(
                name,
                "ניהול השאלות",
                250,
                "דן",
                "כהן",
                "dan@example.com",
                "0500000000",
                "מכללת ספיר"
        );
    }

    @Test
    void unregisteredUserCannotAddProject() {
        ProjectSystem system = new ProjectSystem();

        system.login("dan");

        int code = addProject(system, "ניהול ספרייה");

        assertEquals(0, code);
    }

    @Test
    void registeredUserWithoutLoginCannotAddProject() {
        ProjectSystem system = new ProjectSystem();

        system.registerUser("dan");

        int code = addProject(system, "ניהול ספרייה");

        assertEquals(0, code);
    }

    @Test
    void registeredUserCanAddProjectAfterLogin() {
        ProjectSystem system = new ProjectSystem();

        system.registerUser("dan");
        system.login("dan");

        int code = addProject(system, "ניהול ספרייה");

        assertTrue(code > 0);
    }

    @Test
    void uniqueProjectCodes() {
        ProjectSystem system = new ProjectSystem();

        system.registerUser("dan");
        system.login("dan");

        int firstCode = addProject(system, "ניהול ספרייה");
        int secondCode = addProject(system, "ניהול חנות");

        assertTrue(firstCode > 0);
        assertTrue(secondCode > 0);
        assertNotEquals(firstCode, secondCode);
    }
}