package in.trueid.hr.notification.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@Component
@Slf4j
public class EmployeeClient {

    private static final String EMPLOYEE_SERVICE_BASE_URL = "http://EMPLOYEE-SERVICE";

    private final RestClient restClient;

    public EmployeeClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl(EMPLOYEE_SERVICE_BASE_URL)
                .build();
    }

    @CircuitBreaker(name = "employeeService", fallbackMethod = "getEmployeeByIdFallback")
    @Retry(name = "employeeService")
    public EmployeeSummary getEmployeeById(Long employeeId) {
        try {
            EmployeeSummary employee = restClient.get()
                    .uri("/api/employees/{id}", employeeId)
                    .retrieve()
                    .body(EmployeeSummary.class);

            if (employee == null || employee.id() == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Invalid response from EMPLOYEE-SERVICE"
                );
            }

            return employee;

        } catch (HttpClientErrorException.NotFound ex) {
            log.warn("Employee not found: employeeId={}", employeeId);
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid employeeId: employee not found with id " + employeeId
            );

        } catch (HttpClientErrorException ex) {
            log.error(
                    "Employee service returned HTTP {} for employeeId={}",
                    ex.getStatusCode(),
                    employeeId,
                    ex
            );
            throw new ResponseStatusException(
                    ex.getStatusCode(),
                    "Failed to fetch employee from EMPLOYEE-SERVICE"
            );

        } catch (RestClientException ex) {
            log.error(
                    "Failed to communicate with EMPLOYEE-SERVICE for employeeId={}",
                    employeeId,
                    ex
            );
            throw ex; // Let @Retry and @CircuitBreaker see the real transport failure
        }
    }

    private EmployeeSummary getEmployeeByIdFallback(Long employeeId, Throwable ex) {
        if (ex instanceof ResponseStatusException rse && rse.getStatusCode().is4xxClientError()) {
            throw rse;
        }

        log.warn(
                "Fallback triggered for EMPLOYEE-SERVICE getEmployeeById employeeId={}: {}",
                employeeId,
                ex.getMessage()
        );

        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Employee service is temporarily unavailable; please try again later"
        );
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