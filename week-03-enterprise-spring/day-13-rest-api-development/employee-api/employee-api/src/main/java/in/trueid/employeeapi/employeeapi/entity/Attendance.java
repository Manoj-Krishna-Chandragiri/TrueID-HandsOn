package in.trueid.employeeapi.employeeapi.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.apache.logging.log4j.message.StringFormattedMessage;

import java.time.LocalDate;

@Entity
@Table(name = "ATTENDANCE_DTLS", uniqueConstraints = @UniqueConstraint(columnNames = {"employee_id","attendance_date"}))
@Getter
@Setter
@NoArgsConstructor
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer attendanceId;

    @NotNull(message = "Attendance is required")
    @Column(name = "attendance_date", nullable = false)
    private LocalDate attendanceDate;

    @NotBlank(message = "Status is required")
    @Column(nullable = false)
    private String status;

    @NotNull(message = "Employee is required")
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Employee employee;


    public Attendance(LocalDate attendanceDate, String status, Employee employee){
        this.attendanceDate=attendanceDate;
        this.status=status;
        this.employee=employee;
    }

}
