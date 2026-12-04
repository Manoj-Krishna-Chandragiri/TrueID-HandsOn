package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.dto.EmployeeRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.EmployeeResponseDTO;
import in.trueid.employeeapi.employeeapi.entity.Department;
import in.trueid.employeeapi.employeeapi.entity.Employee;
import in.trueid.employeeapi.employeeapi.exception.EmployeeNotFoundException;
import in.trueid.employeeapi.employeeapi.mapper.EmployeeMapper;
import in.trueid.employeeapi.employeeapi.repository.DepartmentRepository;
import in.trueid.employeeapi.employeeapi.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void getById_shouldReturnResponseDTO_whenEmployeeExists() {
        Department dept = new Department("Engineering", null);

        Employee emp = new Employee();
        emp.setEmpId(1);
        emp.setName("Manoj Krishna");
        emp.setEmail("manoj@example.com");
        emp.setSalary(95000.0);
        emp.setDepartment(dept);

        EmployeeResponseDTO expected = new EmployeeResponseDTO();
        expected.setEmpId(1);
        expected.setName("Manoj Krishna");
        expected.setEmail("manoj@example.com");
        expected.setDepartment("Engineering");
        expected.setSalary(95000.0);

        when(employeeRepository.findById(1)).thenReturn(Optional.of(emp));
        when(employeeMapper.toResponseDTO(emp)).thenReturn(expected);

        EmployeeResponseDTO actual = employeeService.getById(1);

        assertEquals(expected, actual);
        assertEquals("Manoj Krishna", actual.getName());
        verify(employeeRepository).findById(1);
        verify(employeeMapper).toResponseDTO(emp);
    }

    @Test
    void getById_shouldThrowEmployeeNotFoundException_whenMissing() {
        when(employeeRepository.findById(44)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> employeeService.getById(44));
    }

    @Test
    void create_shouldResolveDepartmentAndSaveEmployee() {
        EmployeeRequestDTO req = new EmployeeRequestDTO();
        req.setName("Manoj Krishna");
        req.setEmail("manoj@example.com");
        req.setDepartment("Engineering");
        req.setSalary(95000.0);

        Department dept = new Department("Engineering", null);

        Employee entity = new Employee();
        entity.setName("Manoj Krishna");
        entity.setEmail("manoj@example.com");
        entity.setSalary(95000.0);
        entity.setDepartment(dept);

        Employee saved = new Employee();
        saved.setEmpId(1);
        saved.setName("Manoj Krishna");
        saved.setEmail("manoj@example.com");
        saved.setSalary(95000.0);
        saved.setDepartment(dept);

        EmployeeResponseDTO expected = new EmployeeResponseDTO();
        expected.setEmpId(1);
        expected.setName("Manoj Krishna");
        expected.setEmail("manoj@example.com");
        expected.setDepartment("Engineering");
        expected.setSalary(95000.0);

        when(departmentRepository.findByNameIgnoreCase("Engineering")).thenReturn(Optional.of(dept));
        when(employeeMapper.toEntity(req, dept)).thenReturn(entity);
        when(employeeRepository.save(entity)).thenReturn(saved);
        when(employeeMapper.toResponseDTO(saved)).thenReturn(expected);

        EmployeeResponseDTO actual = employeeService.create(req);

        assertEquals(1, actual.getEmpId());
        assertEquals("Engineering", actual.getDepartment());
        verify(employeeRepository).save(entity);
    }
}