package ma.optitime.backend.service;

import ma.optitime.backend.dto.request.AuditLogRequest;
import ma.optitime.backend.dto.response.AuditLogResponse;

import java.util.List;

public interface IAuditLogService {
    List<AuditLogResponse> getAllLogs();
    AuditLogResponse getLogById(Long id);
    AuditLogResponse createLog(AuditLogRequest request);
    void deleteLog(Long id);
    List<AuditLogResponse> getLogsByUser(Long userId);
    List<AuditLogResponse> getLogsByEntity(String entity);
    List<AuditLogResponse> getLogsByAction(String action);
}

