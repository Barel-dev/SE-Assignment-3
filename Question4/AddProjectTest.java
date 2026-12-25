package Question4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AddProjectTest {

    @Test
    void addValidProject() {
        ProjectSystem system = new ProjectSystem();

        system.registerUser("dan");
        system.login("dan");

        int code = system.addProject(
                "ניהול ספרייה",
                "ניהול השאלות",
                250,
                "דן",
                "כהן",
                "dan@example.com",
                "0500000000",
                "מכללת ספיר");

        assertTrue(code > 0);
        assertEquals("בבדיקה", system.getProjectStatus(code));
    }

    private int addProjectWithHours(int hours) {
        ProjectSystem system = new ProjectSystem();

        system.registerUser("dan");
        system.login("dan");

        return system.addProject(
                "ניהול ספרייה",
                "ניהול השאלות",
                hours,
                "דן",
                "כהן",
                "dan@example.com",
                "0500000000",
                "מכללת ספיר");
    }

    @Test
    void validHoursBoundaries() {
        assertTrue(addProjectWithHours(200) > 0);
        assertTrue(addProjectWithHours(300) > 0);
    }

    @Test
    void invalidHours() {
        assertEquals(0, addProjectWithHours(-10));
        assertEquals(0, addProjectWithHours(0));
        assertEquals(0, addProjectWithHours(199));
        assertEquals(0, addProjectWithHours(301));
    }
}