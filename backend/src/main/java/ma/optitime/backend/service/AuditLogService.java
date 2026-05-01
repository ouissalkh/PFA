package ma.optitime.backend.service;

import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.request.AuditLogRequest;
import ma.optitime.backend.dto.response.AuditLogResponse;
import ma.optitime.backend.entity.AuditLog;
import ma.optitime.backend.mapper.AuditLogMapper;
import ma.optitime.backend.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuditLogService implements IAuditLogService {

    private final AuditLogRepository auditLogRepository;
    private final AuditLogMapper auditLogMapper;

    @Override
    public AuditLogResponse createLog(AuditLogRequest request) {
        //Plus de User, juste userId directement
        AuditLog log = AuditLog.builder()
                .userId(request.userId())
                .action(request.action())
                .entity(request.entity())
                .timestamp(LocalDateTime.now())
                .details(request.details())
                .build();

        return auditLogMapper.toResponse(auditLogRepository.save(log));
    }

    @Override
    public List<AuditLogResponse> getAllLogs() {
        return auditLogRepository.findAll()
                .stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AuditLogResponse getLogById(Long id) {
        AuditLog log = auditLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Log not found with id: " + id));
        return auditLogMapper.toResponse(log);
    }

    @Override
    public List<AuditLogResponse> getLogsByUser(Long userId) {
        return auditLogRepository.findByUserId(userId)
                .stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());
    }
    @Override
    public List<AuditLogResponse> getLogsByEntity(String entity) {
        return auditLogRepository.findByEntity(entity)
                .stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());
    }
    @Override
    public List<AuditLogResponse> getLogsByAction(String action) {
        return auditLogRepository.findByAction(action)
                .stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteLog(Long id) {
        if (!auditLogRepository.existsById(id)) {
            throw new RuntimeException("Log not found with id: " + id);
        }
        auditLogRepository.deleteById(id);
    }

}
