package in.trueid.hr.notification.ai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "app.ai.dlq-triage", name = "enabled", havingValue = "true")
public class DlqTriageAiService {

    private static final Logger log = LoggerFactory.getLogger(DlqTriageAiService.class);

    private final ChatClient chatClient;

    public DlqTriageAiService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public DlqDiagnosis diagnose(String payload, String exceptionMessage) {
        try {
            DlqDiagnosis diagnosis = chatClient.prompt()
                    .system("""
                            You are a backend triage assistant for an HR notification DLQ.
                            Classify the failure concisely. Never invent IDs or stack frames.
                            """)
                    .user("""
                            Payload: %s
                            Error: %s
                            """.formatted(payload, exceptionMessage))
                    .call()
                    .entity(DlqDiagnosis.class);

            return diagnosis != null ? diagnosis : fallbackDiagnosis(exceptionMessage);
        } catch (Exception ex) {
            log.warn("DLQ AI triage failed; returning fallback diagnosis: {}", ex.getMessage());
            return fallbackDiagnosis(exceptionMessage);
        }
    }

    private DlqDiagnosis fallbackDiagnosis(String exceptionMessage) {
        String safeError = (exceptionMessage == null || exceptionMessage.isBlank())
                ? "Unknown failure"
                : exceptionMessage;
        return new DlqDiagnosis(
                "AI_UNAVAILABLE",
                true,
                "AI triage unavailable; original error: " + safeError,
                "Inspect DLQ payload and retry manually once service/quota recovers"
        );
    }
}