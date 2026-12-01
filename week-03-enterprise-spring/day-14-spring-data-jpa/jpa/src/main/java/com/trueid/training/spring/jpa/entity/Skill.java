package  com.trueid.training.spring.jpa.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "skills")
public class Skill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 60)
    private String name;

    @ManyToMany(mappedBy = "skills")
    private Set<Employee> employees = new HashSet<>();

    protected Skill() {}

    public Skill(String name) { this.name = name; }
    public Long getId() { return id; }
    public String getName() { return name; }
    public Set<Employee> getEmployees() { return employees; }
}
