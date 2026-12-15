package in.trueid.hr.attendance.client;

import in.trueid.hr.attendance.dto.EmployeeResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
public class EmployeeClient {

    private static final String EMPLOYEE_SERVICE_BASE_URL = "http://EMPLOYEE-SERVICE";

    private final RestClient restClient;

    public EmployeeClient(RestClient.Builder loadBalancedRestClientBuilder) {
        this.restClient = loadBalancedRestClientBuilder
                .baseUrl(EMPLOYEE_SERVICE_BASE_URL)
                .build();
    }

    public EmployeeResponse getEmployeeById(Long employeeId) {
        try {
            return restClient.get()
                    .uri("/api/employees/{id}", employeeId)
                    .retrieve()
                    .body(EmployeeResponse.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid employeeId: employee not found with id " + employeeId
            );
        } catch (HttpClientErrorException ex) {
            throw new ResponseStatusException(
                    ex.getStatusCode(),
                    "Failed to fetch employee from EMPLOYEE-SERVICE: " + ex.getStatusText()
            );
        }
    }
}