package in.trueid.hr.employee_service;

import in.trueid.hr.employee.EmployeeServiceApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(classes = EmployeeServiceApplication.class)
@ActiveProfiles("test")
class EmployeeServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}