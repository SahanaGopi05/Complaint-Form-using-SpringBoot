package learning.digitalassignment.Complaints.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String role; // STUDENT or ADMIN
    private String yearOfStudy;
    private String department;
    private String regNo;

    public User() {}

    public User(String name, String role, String yearOfStudy, String department, String regNo) {
        this.name = name;
        this.role = role;
        this.yearOfStudy = yearOfStudy;
        this.department = department;
        this.regNo = regNo;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getYearOfStudy() { return yearOfStudy; }
    public void setYearOfStudy(String yearOfStudy) { this.yearOfStudy = yearOfStudy; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public boolean isAdmin() { return "ADMIN".equalsIgnoreCase(role); }
}
