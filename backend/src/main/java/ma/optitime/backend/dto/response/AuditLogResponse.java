package ma.optitime.backend.dto.response;

import java.time.LocalDateTime;

public record AuditLogResponse(
        Long id,
        Long userId,
        String action,
        String entity,
        LocalDateTime timestamp,
        String details
) {}