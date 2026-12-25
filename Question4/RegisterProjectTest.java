package Question4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RegisterProjectTest {

    private ProjectSystem system = new ProjectSystem();
    private String[] team = {"101", "102"};

    private int createProject() {
        system.registerUser("dan");
        system.login("dan");
        int code = system.addProject("ניהול ספרייה", "ניהול השאלות", 250,
                "דן", "כהן", "dan@example.com", "0500000000", "מכללת ספיר");
        assertTrue(code > 0);
        system.registerStudent("101");
        system.registerStudent("102");
        system.registerStudent("103");
        system.login("101");
        return code;
    }

    private int approvedProject(String supervisor) {
        int code = createProject();
        assertTrue(system.approveProject(code, supervisor));
        return code;
    }

    // A rejected request must leave the existing project unchanged.
    private void checkRejection(int code, String[] ids, String supervisor) {
        Project project = system.getProject(code);
        String oldStatus = project.getStatus();
        String oldSupervisor = project.getSupervisor();
        String[] oldTeam = project.getTeam();

        RegistrationResult result = system.registerForProject(code, ids, supervisor);

        assertEquals(0, result.getAccessCode());
        assertNotNull(result.getReason());
        assertFalse(result.getReason().isBlank());
        Project saved = system.getProject(code);
        assertEquals(oldStatus, saved.getStatus());
        assertEquals(oldSupervisor, saved.getSupervisor());
        assertArrayEquals(oldTeam, saved.getTeam());
    }

    @Test
    void registerTeamWithNewSupervisor() {
        int code = approvedProject(null);
        RegistrationResult result = system.registerForProject(code, team, "דני");

        assertTrue(result.getAccessCode() > 0);
        Project project = system.getProject(code);
        assertEquals("בביצוע", project.getStatus());
        assertArrayEquals(team, project.getTeam());
        assertEquals("דני", project.getSupervisor());
    }

    @Test
    void secondStudentCanRegisterWithAssignedSupervisor() {
        int code = approvedProject("דני");
        system.login("102");
        RegistrationResult result = system.registerForProject(code, team, "דני");
        assertTrue(result.getAccessCode() > 0);
        assertEquals("דני", system.getProject(code).getSupervisor());
    }

    @Test
    void cannotChangeAssignedSupervisor() {
        int code = approvedProject("דני");
        checkRejection(code, team, "נועה");
    }

    @Test
    void supervisorIsRequired() {
        int code = approvedProject(null);
        checkRejection(code, team, null);
        checkRejection(code, team, "");
        checkRejection(code, team, "   ");
    }

    @Test
    void rejectDuplicateIdAndAllowRetry() {
        int code = approvedProject(null);
        checkRejection(code, new String[]{"101", "101"}, "דני");
        assertTrue(system.registerForProject(code, team, "דני").getAccessCode() > 0);
    }

    @Test
    void requireExactlyTwoStudents() {
        int code = approvedProject(null);
        checkRejection(code, null, "דני");
        checkRejection(code, new String[]{}, "דני");
        checkRejection(code, new String[]{"101"}, "דני");
        checkRejection(code, new String[]{"101", "102", "103"}, "דני");
    }

    @Test
    void bothStudentsMustBeRegistered() {
        int code = approvedProject(null);
        checkRejection(code, new String[]{"101", "999"}, "דני");
        checkRejection(code, new String[]{"101", "dan"}, "דני");
        checkRejection(code, new String[]{"101", null}, "דני");
    }

    @Test
    void requireStudentLogin() {
        int code = approvedProject(null);
        system.login("dan");
        checkRejection(code, team, "דני");
        system.login("unknown");
        checkRejection(code, team, "דני");
    }

    @Test
    void currentStudentMustBeOnTeam() {
        int code = approvedProject(null);
        system.login("103");
        checkRejection(code, team, "דני");
    }

    @Test
    void rejectUnknownProject() {
        int code = createProject();
        RegistrationResult result = system.registerForProject(code + 1, team, "דני");
        assertEquals(0, result.getAccessCode());
        assertNotNull(result.getReason());
        assertFalse(result.getReason().isBlank());
        assertEquals(1, system.getProjectCount());
    }

    @Test
    void projectMustBeApproved() {
        int code = createProject();
        checkRejection(code, team, "דני");
        assertTrue(system.rejectProject(code));
        checkRejection(code, team, "דני");
    }

    @Test
    void cannotReplaceRegisteredTeam() {
        int code = approvedProject(null);
        assertTrue(system.registerForProject(code, team, "דני").getAccessCode() > 0);
        checkRejection(code, new String[]{"101", "103"}, "דני");
    }
}
