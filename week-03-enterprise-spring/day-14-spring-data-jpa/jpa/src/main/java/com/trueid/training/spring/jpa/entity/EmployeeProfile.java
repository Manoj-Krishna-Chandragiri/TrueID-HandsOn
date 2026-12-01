package  com.trueid.training.spring.jpa.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employee_profiles")
public class EmployeeProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 20)
    private String phone;

    @Column(length = 300)
    private String address;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false, unique = true)
    private Employee employee;

    protected EmployeeProfile() {}

    public EmployeeProfile(String phone, String address) {
        this.phone = phone;
        this.address = address;
    }

    public void setEmployee(Employee employee) { this.employee = employee; }
    public Long getId() { return id; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
}
