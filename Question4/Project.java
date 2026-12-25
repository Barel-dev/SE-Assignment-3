package Question4;

import java.time.LocalDate;

public class Project {

    private int code;
    private String name;
    private String description;
    private int hours;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String organization;
    private LocalDate creationDate;
    private String status;
    private String supervisor;
    private String[] team = new String[0];

    public Project(int code, String name, String description,
                   int hours, String firstName, String lastName,
                   String email, String phone, String organization,
                   LocalDate creationDate) {

        this.code = code;
        this.name = name;
        this.description = description;
        this.hours = hours;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.organization = organization;
        this.creationDate = creationDate;
        this.status = "בבדיקה";
    }

    void approve(String supervisor) {
        this.supervisor = supervisor;
        status = "מאושר";
    }

    void reject() {
        status = "נדחה";
    }

    void registerTeam(String[] studentIds, String supervisor) {
        team = studentIds.clone();
        this.supervisor = supervisor;
        status = "בביצוע";
    }

    public int getCode() { return code; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getHours() { return hours; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getOrganization() { return organization; }
    public LocalDate getCreationDate() { return creationDate; }
    public String getStatus() { return status; }
    public String getSupervisor() { return supervisor; }
    public String[] getTeam() { return team.clone(); }
}
