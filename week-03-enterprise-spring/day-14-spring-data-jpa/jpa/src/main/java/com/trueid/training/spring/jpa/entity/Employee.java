package  com.trueid.training.spring.jpa.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "employees", indexes = {
        @Index(name = "idx_employee_department", columnList = "department_id"),
        @Index(name = "idx_employee_email", columnList = "email", unique = true)
})
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal salary;

    private LocalDate joiningDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private EmployeeProfile profile;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Attendance> attendanceRecords = new ArrayList<>();

    @ManyToMany
    @JoinTable(name = "employee_skills",
            joinColumns = @JoinColumn(name = "employee_id"),
            inverseJoinColumns = @JoinColumn(name = "skill_id"))
    private Set<Skill> skills = new HashSet<>();

    @Version
    private Long version;

    protected Employee() {}

    public Employee(String name, String email, BigDecimal salary, LocalDate joiningDate) {
        this.name = name;
        this.email = email;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }

    public void assignProfile(EmployeeProfile profile) {
        this.profile = profile;
        profile.setEmployee(this);
    }

    public void addAttendance(Attendance attendance) {
        attendanceRecords.add(attendance);
        attendance.setEmployee(this);
    }

    public void addSkill(Skill skill) {
        skills.add(skill);
        skill.getEmployees().add(this);
    }

    @PrePersist
    @PreUpdate
    private void validateSalary() {
        if (salary == null || salary.signum() < 0) {
            throw new IllegalStateException("Salary cannot be null or negative");
        }
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public LocalDate getJoiningDate() { return joiningDate; }
    public void setJoiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public EmployeeProfile getProfile() { return profile; }
    public List<Attendance> getAttendanceRecords() { return attendanceRecords; }
    public Set<Skill> getSkills() { return skills; }
    public Long getVersion() { return version; }
}
