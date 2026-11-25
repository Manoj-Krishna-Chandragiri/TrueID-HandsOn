package com.trueid.training.service;

import com.trueid.training.dto.EmployeeRequest;
import com.trueid.training.dto.EmployeeResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {
    EmployeeResponse create(EmployeeRequest request);
    EmployeeResponse getById(Long id);
    Page<EmployeeResponse> getAll(String department, Pageable pageable);
    EmployeeResponse update(Long id, EmployeeRequest request);
    void delete(Long id);
}