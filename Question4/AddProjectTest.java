package Question4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AddProjectTest {

    private ProjectSystem createLoggedInSystem() {
        ProjectSystem system = new ProjectSystem();
        system.registerUser("dan");
        system.login("dan");
        return system;
    }

    @Test
    void addValidProject() {
        ProjectSystem system = createLoggedInSystem();

        int code = system.addProject(
                "ניהול ספרייה",
                "ניהול השאלות",
                250,
                "דן",
                "כהן",
                "dan@example.com",
                "0500000000",
                "מכללת ספיר"
        );

        assertTrue(code > 0);
        assertEquals("בבדיקה", system.getProjectStatus(code));
    }

    private int addProjectWithHours(int hours) {
        ProjectSystem system = createLoggedInSystem();

        return system.addProject(
                "ניהול ספרייה",
                "ניהול השאלות",
                hours,
                "דן",
                "כהן",
                "dan@example.com",
                "0500000000",
                "מכללת ספיר"
        );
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

    @Test
    void invalidRequiredFields() {
        String[] invalidValues = {null, "", "   "};

        for (String value : invalidValues) {
            for (int i = 0; i < 6; i++) {

                ProjectSystem system = createLoggedInSystem();

                String[] fields = {
                        "ניהול ספרייה",
                        "ניהול השאלות",
                        "דן",
                        "כהן",
                        "dan@example.com",
                        "0500000000"
                };

                fields[i] = value;

                int code = system.addProject(
                        fields[0], fields[1], 250,
                        fields[2], fields[3], fields[4],
                        fields[5], "מכללת ספיר"
                );

                assertEquals(0, code);
            }
        }
    }

    @Test
    void optionalOrganization() {
        String[] organizations = {null, "", "   "};

        for (String organization : organizations) {
            ProjectSystem system = createLoggedInSystem();

            int code = system.addProject(
                    "ניהול ספרייה",
                    "ניהול השאלות",
                    250,
                    "דן",
                    "כהן",
                    "dan@example.com",
                    "0500000000",
                    organization
            );

            assertTrue(code > 0);
        }
    }
}