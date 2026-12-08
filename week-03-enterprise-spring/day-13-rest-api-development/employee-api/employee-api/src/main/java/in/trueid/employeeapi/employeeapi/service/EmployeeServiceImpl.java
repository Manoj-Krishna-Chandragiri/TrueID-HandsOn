package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.audit.Auditable;
import in.trueid.employeeapi.employeeapi.dto.EmployeeRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.EmployeeResponseDTO;
import in.trueid.employeeapi.employeeapi.entity.Department;
import in.trueid.employeeapi.employeeapi.entity.Employee;
import in.trueid.employeeapi.employeeapi.exception.EmployeeNotFoundException;
import in.trueid.employeeapi.employeeapi.mapper.EmployeeMapper;
import in.trueid.employeeapi.employeeapi.notification.EmployeeCreatedEvent;
import in.trueid.employeeapi.employeeapi.repository.DepartmentRepository;
import in.trueid.employeeapi.employeeapi.repository.EmployeeRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeMapper employeeMapper;
    private final ApplicationEventPublisher eventPublisher;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository,
            EmployeeMapper employeeMapper,
            ApplicationEventPublisher eventPublisher
    ) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.employeeMapper = employeeMapper;
        this.eventPublisher=eventPublisher;
    }

    private Department resolveDepartment(String departmentName) {
        String trimmed = departmentName.trim();
        return departmentRepository.findByNameIgnoreCase(trimmed)
                .orElseGet(() -> departmentRepository.save(new Department(trimmed, null)));
    }

    @CacheEvict(value = "employees", allEntries = true)
    @Override
    @Transactional
    @Auditable(action = "CREATE_EMPLOYEE", entity = "Employee")
    public EmployeeResponseDTO create(EmployeeRequestDTO requestDTO) {
        Department department = resolveDepartment(requestDTO.getDepartment());
        Employee employee = employeeMapper.toEntity(requestDTO, department);
        Employee saved = employeeRepository.save(employee);
        eventPublisher.publishEvent(new EmployeeCreatedEvent(
                saved.getEmpId(),
                saved.getName(),
                saved.getEmail(),
                department.getName()
        ));
        return employeeMapper.toResponseDTO(saved);
    }

    @CacheEvict(value = "employees", key = "#empId")
    @Override
    @Transactional
    @Auditable(action = "UPDATE_EMPLOYEE", entity = "Employee")
    public EmployeeResponseDTO update(Integer empId, EmployeeRequestDTO requestDTO) {
        Employee existing = employeeRepository.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + empId));

        Department department = resolveDepartment(requestDTO.getDepartment());
        employeeMapper.updateEntityFromDto(requestDTO, department, existing);
        return employeeMapper.toResponseDTO(existing);
    }

    @Cacheable(value = "employees", key = "#empId")
    @Override
    public EmployeeResponseDTO getById(Integer empId) {
        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + empId));
        return employeeMapper.toResponseDTO(employee);
    }

    @Override
    public Page<EmployeeResponseDTO> getEmployees(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return employeeRepository.findAll(pageable).map(employeeMapper::toResponseDTO);
    }

    @CacheEvict(value = "employees", key = "#empId")
    @Override
    @Transactional
    @Auditable(action = "DELETE_EMPLOYEE", entity = "Employee")
    public String deleteById(Integer empId) {
        if (!employeeRepository.existsById(empId)) {
            throw new EmployeeNotFoundException("Employee not found with id: " + empId);
        }
        employeeRepository.deleteById(empId);
        return "DELETED";
    }

    @Override
    public Page<EmployeeResponseDTO> searchEmployees(
            String department,
            String name,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        boolean hasDept = department != null && !department.isBlank();
        boolean hasName = name != null && !name.isBlank();

        Page<Employee> pageResult;
        if (hasDept && hasName) {
            pageResult = employeeRepository.findByDepartment_NameIgnoreCaseAndNameContainingIgnoreCase(
                    department.trim(), name.trim(), pageable
            );
        } else if (hasDept) {
            pageResult = employeeRepository.findByDepartment_NameIgnoreCase(department.trim(), pageable);
        } else if (hasName) {
            pageResult = employeeRepository.findByNameContainingIgnoreCase(name.trim(), pageable);
        } else {
            pageResult = employeeRepository.findAll(pageable);
        }
        return pageResult.map(employeeMapper::toResponseDTO);
    }

    @Override
    public Page<EmployeeResponseDTO> findHighEarnersInDepartment(
            String department,
            Double minSalary,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Employee> result = employeeRepository.findHighEarnersWithDepartment(
                department.trim(), minSalary, pageable
        );
        return result.map(employeeMapper::toResponseDTO);
    }
}