package in.trueid.hr.attendance_service;

import in.trueid.hr.attendance.AttendanceServiceApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(classes = AttendanceServiceApplication.class)
@ActiveProfiles("test")
class AttendanceServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}