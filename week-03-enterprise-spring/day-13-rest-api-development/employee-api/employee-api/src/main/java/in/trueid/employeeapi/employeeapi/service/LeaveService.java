package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.dto.LeaveApplyRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.LeaveResponseDTO;

import java.util.List;

public interface LeaveService {

    LeaveResponseDTO applyLeave(Integer empId, LeaveApplyRequestDTO requestDTO);

    LeaveResponseDTO approveLeave(Integer leaveId);

    LeaveResponseDTO rejectLeave(Integer leaveId);

    List<LeaveResponseDTO> getLeavesByEmployee(Integer empId);

    List<LeaveResponseDTO> getLeavesByStatus(String status);
}