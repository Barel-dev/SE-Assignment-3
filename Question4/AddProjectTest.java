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
                "מכללת ספיר"
        );

        assertTrue(code > 0);
        assertEquals("בבדיקה", system.getProjectStatus(code));
    }
}