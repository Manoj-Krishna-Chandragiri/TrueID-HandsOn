package in.trueid.employeeapi.employeeapi.notification;

public record EmployeeCreatedEvent(
        Integer employeeId,
        String name,
        String email,
        String departmentName
) {
}
