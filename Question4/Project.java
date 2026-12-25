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

    public int getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public String getStatus() {
        return status;
    }
}