package in.trueid.employeeapi.employeeapi.exception;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiError {
    private String errorCode;
    private String errorDescription;
    private LocalDateTime timestamp;
}
