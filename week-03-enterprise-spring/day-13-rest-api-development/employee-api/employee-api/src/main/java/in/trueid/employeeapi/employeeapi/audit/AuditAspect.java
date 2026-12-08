package in.trueid.employeeapi.employeeapi.audit;

import in.trueid.employeeapi.employeeapi.dto.AttendanceResponseDTO;
import in.trueid.employeeapi.employeeapi.dto.EmployeeResponseDTO;
import in.trueid.employeeapi.employeeapi.dto.LeaveResponseDTO;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditAspect {

    private static final Logger log = LoggerFactory.getLogger(AuditAspect.class);

    private final AuditLogRepository auditLogRepository;

    public AuditAspect(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @AfterReturning(pointcut = "@annotation(auditable)", returning = "result")
    public void recordSuccess(JoinPoint joinPoint, Auditable auditable, Object result) {
        String username = resolveUsername();
        String targetId = resolveTargetId(joinPoint.getArgs(), result);
        String methodName = joinPoint.getSignature().toShortString();
        String details = "Completed " + methodName;

        saveAudit(username, auditable.action(), auditable.entity(), targetId, methodName, "SUCCESS", details);
    }

    @AfterThrowing(pointcut = "@annotation(auditable)", throwing = "ex")
    public void recordFailure(JoinPoint joinPoint, Auditable auditable, Throwable ex) {
        String username = resolveUsername();
        String targetId = resolveTargetId(joinPoint.getArgs(), null);
        String methodName = joinPoint.getSignature().toShortString();
        String details = ex.getClass().getSimpleName() + ": " + ex.getMessage();
        if (details.length() > 480) {
            details = details.substring(0, 480);
        }

        saveAudit(username, auditable.action(), auditable.entity(), targetId, methodName, "FAILED", details);
    }

    private void saveAudit(
            String username,
            String action,
            String entity,
            String targetId,
            String methodName,
            String status,
            String details
    ) {
        log.info("AUDIT | user={} | action={} | entity={} | targetId={} | status={} | method={}",
                username, action, entity, targetId, status, methodName);
        try {
            AuditLog entry = new AuditLog(
                    username,
                    action,
                    entity,
                    targetId,
                    methodName,
                    status,
                    details,
                    LocalDateTime.now()
            );
            auditLogRepository.save(entry);
        } catch (Exception ex) {
            log.warn("Failed to persist audit log entry: {}", ex.getMessage());
        }
    }

    private String resolveUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            return "anonymous";
        }
        return auth.getName();
    }

    private String resolveTargetId(Object[] args, Object result) {
        if (args != null && args.length > 0 && args[0] instanceof Integer firstId) {
            return String.valueOf(firstId);
        }
        if (result instanceof EmployeeResponseDTO empDto && empDto.getEmpId() != null) {
            return String.valueOf(empDto.getEmpId());
        }
        if (result instanceof LeaveResponseDTO leaveDto && leaveDto.leaveId() != null) {
            return String.valueOf(leaveDto.leaveId());
        }
        if (result instanceof AttendanceResponseDTO attDto && attDto.attendanceId() != null) {
            return String.valueOf(attDto.attendanceId());
        }
        return null;
    }
}