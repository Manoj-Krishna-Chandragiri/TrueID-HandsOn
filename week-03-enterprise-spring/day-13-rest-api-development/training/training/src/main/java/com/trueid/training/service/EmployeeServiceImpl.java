package com.trueid.training.service;

import com.trueid.training.dto.EmployeeRequest;
import com.trueid.training.dto.EmployeeResponse;
import com.trueid.training.entity.Employee;
import com.trueid.training.exception.ResourceNotFoundException;
import com.trueid.training.mapper.EmployeeMapper;
import com.trueid.training.repository.EmployeeRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeServiceImpl(EmployeeRepository repository, EmployeeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public EmployeeResponse create(EmployeeRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        if (repository.existsByEmail(normalizedEmail)) {
            throw new DataIntegrityViolationException("Employee with email '" + normalizedEmail + "' already exists");
        }
        Employee saved = repository.save(mapper.toEntity(request));
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse getById(Long id) {
        return mapper.toResponse(findEmployeeOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponse> getAll(String department, Pageable pageable) {
        Page<Employee> page = (department != null && !department.isBlank())
                ? repository.findByDepartmentIgnoreCase(department.trim(), pageable)
                : repository.findAll(pageable);
        return page.map(mapper::toResponse);
    }

    @Override
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee existing = findEmployeeOrThrow(id);
        String normalizedEmail = request.email().trim().toLowerCase();
        if (repository.existsByEmailAndIdNot(normalizedEmail, id)) {
            throw new DataIntegrityViolationException("Employee with email '" + normalizedEmail + "' already exists");
        }
        mapper.updateEntity(existing, request);
        return mapper.toResponse(repository.save(existing));
    }

    @Override
    public void delete(Long id) {
        Employee existing = findEmployeeOrThrow(id);
        repository.delete(existing);
    }

    private Employee findEmployeeOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
    }
}