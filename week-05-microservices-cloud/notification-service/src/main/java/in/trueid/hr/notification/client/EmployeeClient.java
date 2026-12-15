package in.trueid.hr.notification.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@Component
@RequiredArgsConstructor
@Slf4j
public class EmployeeClient {

    private final RestClient restClient;

    public EmployeeSummary getEmployeeById(Long employeeId) {
        try {
            EmployeeSummary employee = restClient.get()
                    .uri("http://EMPLOYEE-SERVICE/api/employees/{id}", employeeId)
                    .retrieve()
                    .body(EmployeeSummary.class);

            if (employee == null || employee.id() == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Employee not found with id: " + employeeId
                );
            }
            return employee;
        } catch (HttpClientErrorException.NotFound ex) {
            log.warn("Employee lookup failed with 404 for employeeId={}", employeeId);
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Employee not found with id: " + employeeId
            );
        } catch (RestClientException ex) {
            log.error("Failed to reach EMPLOYEE-SERVICE for employeeId={}", employeeId, ex);
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Employee service is currently unavailable"
            );
        }
    }

    public record EmployeeSummary(
            Long id,
            String name,
            String email,
            String department,
            String role
    ) {
    }
}