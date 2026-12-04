package in.trueid.employeeapi.employeeapi.controller;

import in.trueid.employeeapi.employeeapi.dto.EmployeeResponseDTO;
import in.trueid.employeeapi.employeeapi.exception.EmployeeNotFoundException;
import in.trueid.employeeapi.employeeapi.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeRestController.class)
class EmployeeRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @Test
    void getById_shouldReturn200WithEmployeeJson() throws Exception {
        EmployeeResponseDTO dto = new EmployeeResponseDTO(1, "Manoj Krishna", "manoj@example.com", "Engineering", 95000.0);
        when(employeeService.getById(1)).thenReturn(dto);

        mockMvc.perform(get("/api/employee/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.empId").value(1))
                .andExpect(jsonPath("$.department").value("Engineering"));
    }

    @Test
    void getById_shouldReturn404WithApiErrorJson_whenNotFound() throws Exception {
        when(employeeService.getById(44)).thenThrow(new EmployeeNotFoundException("Employee not found with id: 44"));

        mockMvc.perform(get("/api/employee/44"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("EMPLOYEE_NOT_FOUND"));
    }
}