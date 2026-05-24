package ma.optitime.backend.mapper;

import ma.optitime.backend.dto.response.AuditLogResponse;
import ma.optitime.backend.entity.AuditLog;
import org.springframework.stereotype.Component;

@Component
public class AuditLogMapper {

    public AuditLogResponse toResponse(AuditLog log) {
        if (log == null) return null;

        return new AuditLogResponse(
                log.getId(),
                log.getUserId(),
                log.getAction(),
                log.getEntity(),
                log.getTimestamp(),
                log.getDetails()
        );
    }


}