package in.trueid.hr.notification.ai;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notifications/dlq/triage")
public class DlqTriageController {

    private final DlqTriageAiService triageAiService;

    public DlqTriageController(ObjectProvider<DlqTriageAiService> triageAiServiceProvider) {
        this.triageAiService = triageAiServiceProvider.getIfAvailable();
    }

    public record TriageRequest(String payload, String exceptionMessage) {
    }

    @PostMapping
    public ResponseEntity<?> triage(@RequestBody TriageRequest request) {
        if (triageAiService == null) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("AI DLQ triage is disabled. Set app.ai.dlq-triage.enabled=true.");
        }
        DlqDiagnosis diagnosis = triageAiService.diagnose(
                request.payload(),
                request.exceptionMessage()
        );
        return ResponseEntity.ok(diagnosis);
    }
}