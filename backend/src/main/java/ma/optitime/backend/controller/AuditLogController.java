package ma.optitime.backend.controller;

import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.request.AuditLogRequest;
import ma.optitime.backend.dto.response.AuditLogResponse;
import ma.optitime.backend.service.AuditLogService;
import ma.optitime.backend.service.IAuditLogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
@RequiredArgsConstructor
public class AuditLogController {

    private final AuditLogService auditLogService;
    private final IAuditLogService iAuditLogService;

    @PostMapping
    public ResponseEntity<AuditLogResponse> create(@RequestBody AuditLogRequest request) {
        return new ResponseEntity<>(auditLogService.createLog(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AuditLogResponse>> getAll() {
        return ResponseEntity.ok(auditLogService.getAllLogs());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AuditLogResponse>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(auditLogService.getLogsByUser(userId));
    }

    @GetMapping("/entity/{entity}")
    public ResponseEntity<List<AuditLogResponse>> getByEntity(@PathVariable String entity) {
        return ResponseEntity.ok(auditLogService.getLogsByEntity(entity));
    }

    @GetMapping("/action/{action}")
    public ResponseEntity<List<AuditLogResponse>> getByAction(@PathVariable String action) {
        return ResponseEntity.ok(auditLogService.getLogsByAction(action));
    }
}