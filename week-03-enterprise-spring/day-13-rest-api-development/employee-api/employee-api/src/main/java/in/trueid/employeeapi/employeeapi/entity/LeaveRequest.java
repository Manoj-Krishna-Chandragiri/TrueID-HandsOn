package in.trueid.employeeapi.employeeapi.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "LEAVE_REQUEST_DTLS")
@Getter
@Setter
@NoArgsConstructor

public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer leaveId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_id",nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Employee employee;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(nullable = false,length = 255)
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LeaveStatus status;

    public LeaveRequest(Employee employee,  LocalDate startDate, LocalDate endDate, String reason, LeaveStatus status){
        this.employee=employee;
        this.startDate=startDate;
        this.endDate=endDate;
        this.reason=reason;
        this.status=status;
    }
}
