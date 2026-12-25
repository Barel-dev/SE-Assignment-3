package Question4;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProjectDateTest {

    private ProjectSystem createSystem() {
        ProjectSystem system = new ProjectSystem();

        system.registerUser("dan");
        system.login("dan");
        system.setCurrentDate(LocalDate.of(2026, 12, 31));

        return system;
    }

    private int add(ProjectSystem system, String name, int hours) {
        return system.addProject(
                name,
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
    void creationDateIsSaved() {
        ProjectSystem system = createSystem();

        int code = add(system, "Library", 250);

        assertTrue(code > 0);

        system.setCurrentDate(LocalDate.of(2027, 1, 1));

        assertEquals(LocalDate.of(2026, 12, 31),
                system.getCreationDate(code));
    }

    @Test
    void duplicateNameInSameYear() {
        ProjectSystem system = createSystem();

        system.setCurrentDate(LocalDate.of(2026, 1, 1));

        int first = add(system, "  Library", 250);

        assertTrue(first > 0);

        system.setCurrentDate(LocalDate.of(2026, 12, 31));

        system.registerUser("noa");
        system.login("noa");

        int second = system.addProject(
                "Library  ",
                "תיאור אחר",
                200,
                "נועה",
                "לוי",
                "noa@example.com",
                "0500000001",
                "ארגון אחר"
        );

        assertEquals(0, second);
        assertEquals(1, system.getProjectCount());
        assertEquals("בבדיקה", system.getProjectStatus(first));
    }

    @Test
    void sameNameInDifferentYears() {
        ProjectSystem system = createSystem();

        int first = add(system, "Library", 250);

        system.setCurrentDate(LocalDate.of(2027, 1, 1));

        int second = add(system, "Library", 250);

        assertTrue(first > 0);
        assertTrue(second > 0);
        assertNotEquals(first, second);
        assertEquals(2, system.getProjectCount());
    }

    @Test
    void differentLetterCase() {
        ProjectSystem system = createSystem();

        assertTrue(add(system, "Library", 250) > 0);
        assertTrue(add(system, "library", 250) > 0);
    }

    @Test
    void failedAdditionLeavesNoProject() {
        ProjectSystem system = createSystem();

        assertEquals(0, add(system, "Library", 199));
        assertEquals(0, system.getProjectCount());

        assertTrue(add(system, "Library", 250) > 0);
        assertEquals(1, system.getProjectCount());
    }
}