package in.trueid.employeeapi.employeeapi.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmployeeRequestDTO {

    @NotBlank(message = "Name must not be Blank")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 Letters")
    private String name;

    @NotBlank(message = "Mail must not be Blank")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Department must not be blank")
    private String department;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary cannot be Negative")
    private Double salary;
}
