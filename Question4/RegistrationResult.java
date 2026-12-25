package Question4;

public class RegistrationResult {

    private final int accessCode;
    private final String reason;

    private RegistrationResult(int accessCode, String reason) {
        this.accessCode = accessCode;
        this.reason = reason;
    }

    public static RegistrationResult success(int accessCode) {
        return new RegistrationResult(accessCode, null);
    }

    public static RegistrationResult failure(String reason) {
        return new RegistrationResult(0, reason);
    }

    public int getAccessCode() {
        return accessCode;
    }

    public String getReason() {
        return reason;
    }
}
