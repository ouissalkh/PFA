package ma.optitime.backend.service;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.request.AuditLogRequest;
import ma.optitime.backend.dto.response.AuditLogResponse;
import ma.optitime.backend.entity.AuditLog;
import ma.optitime.backend.exception.ResourceNotFoundException;
import ma.optitime.backend.mapper.AuditLogMapper;
import ma.optitime.backend.repository.AuditLogRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
//import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditLogService implements IAuditLogService {

    private final AuditLogRepository auditLogRepository;
    private final AuditLogMapper auditLogMapper;

    @Override
    public Page<AuditLogResponse> getAllLogs(Pageable pageable) {
        return auditLogRepository.findAll(pageable)
                .map(auditLogMapper::toResponse);
    }

    @Override
    public Page<AuditLogResponse> search(Long userId, String entity,
                                         String action, Pageable pageable) {
        Specification<AuditLog> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (userId != null)
                predicates.add(cb.equal(root.get("userId"), userId));
            if (entity != null && !entity.isBlank())
                predicates.add(cb.equal(root.get("entity"), entity));
            if (action != null && !action.isBlank())
                predicates.add(cb.equal(root.get("action"), action));
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        return auditLogRepository.findAll(spec, pageable)
                .map(auditLogMapper::toResponse);
    }

    @Override
    public AuditLogResponse getLogById(Long id) {
        AuditLog log = auditLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AuditLog", id));
        return auditLogMapper.toResponse(log);
    }

//    @Override
//    public AuditLogResponse createLog(AuditLogRequest request) {
//        // Récupérer l'userId depuis Spring Security
//        Long userId = (Long) SecurityContextHolder.getContext()
//                .getAuthentication()
//                .getPrincipal(); // adapte selon ton UserDetails
//
//        AuditLog log = AuditLog.builder()
//                .userId(userId)
//                .entity(request.entity())
//                .action(request.action())
//                .details(request.details())
//                .build();
//
//        return auditLogMapper.toResponse(auditLogRepository.save(log));
//    }
    @Override
    public AuditLogResponse createLog(AuditLogRequest request) {
        AuditLog log = AuditLog.builder()
                .userId(request.userId())
                .entity(request.entity())
                .action(request.action())
                .details(request.details())
                .timestamp(LocalDateTime.now())
                .build();

        return auditLogMapper.toResponse(auditLogRepository.save(log));
    }

    @Override
    public void deleteLog(Long id) {
        if (!auditLogRepository.existsById(id))
            throw new ResourceNotFoundException("AuditLog", id);
        auditLogRepository.deleteById(id);
    }



}