package ma.optitime.backend.controller;

import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.ApiResponse;
import ma.optitime.backend.dto.response.AuditLogResponse;
import ma.optitime.backend.service.IAuditLogService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/audit-logs")
@RequiredArgsConstructor
//@PreAuthorize("hasRole('SUPERADMIN')")
public class AuditLogController {

    private final IAuditLogService auditLogService;


    @GetMapping
    public ResponseEntity<ApiResponse<Page<AuditLogResponse>>> getAll(
            @PageableDefault(size = 20, sort = "createdAt",
                    direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(
                ApiResponse.success(auditLogService.getAllLogs(pageable),
                        "Audit logs retrieved successfully")
        );
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<AuditLogResponse>>> search(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String entity,
            @RequestParam(required = false) String action,
            @PageableDefault(size = 20, sort = "createdAt",
                    direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        auditLogService.search(userId, entity, action, pageable),
                        "Audit logs filtered successfully")
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AuditLogResponse>> getById(
            @PathVariable @Positive Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(auditLogService.getLogById(id),
                        "Audit log found")
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        auditLogService.deleteLog(id);
        return new ResponseEntity<>(ApiResponse.<Void>success(null, "Audit log deleted successfully"), HttpStatus.OK);
    }
}