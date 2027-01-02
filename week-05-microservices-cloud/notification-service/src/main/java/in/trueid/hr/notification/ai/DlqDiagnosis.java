package in.trueid.hr.notification.ai;

public record DlqDiagnosis(
        String category,
        boolean retryable,
        String rootCauseSummary,
        String suggestedFix
) {
}