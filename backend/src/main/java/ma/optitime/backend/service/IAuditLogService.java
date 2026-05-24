package ma.optitime.backend.service;

import ma.optitime.backend.dto.request.AuditLogRequest;
import ma.optitime.backend.dto.response.AuditLogResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IAuditLogService {


    Page<AuditLogResponse> getAllLogs(Pageable pageable);

    Page<AuditLogResponse> search(Long userId, String entity,
                                  String action, Pageable pageable);

    AuditLogResponse getLogById(Long id);


    AuditLogResponse createLog(AuditLogRequest request);


    void deleteLog(Long id);
}