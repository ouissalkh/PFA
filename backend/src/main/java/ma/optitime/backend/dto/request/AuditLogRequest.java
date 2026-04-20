package ma.optitime.backend.dto.request;

public record AuditLogRequest(
        Long userId,
        String action,
        String entity,
        String details
) {}