package in.trueid.employeeapi.employeeapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDTO {
    private Integer empId;
    private String name;
    private String email;
    private String department;
    private Double salary;
}
