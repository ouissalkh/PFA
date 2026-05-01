package ma.optitime.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.ApiResponse;
import ma.optitime.backend.dto.request.GroupRequest;
import ma.optitime.backend.dto.response.GroupResponse;
import ma.optitime.backend.service.AuditLogService;
import ma.optitime.backend.service.GroupService;
import ma.optitime.backend.service.IGroupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;
    private final IGroupService iGroupService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<GroupResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(groupService.getAllGroups(), "Groups retrieved successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GroupResponse>> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(groupService.getGroupById(id), "Group found"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<GroupResponse>> create(@Valid @RequestBody GroupRequest request) {
        return new ResponseEntity<>(
                ApiResponse.success(groupService.createGroup(request), "Group created successfully"),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<GroupResponse>> update(@PathVariable Long id, @Valid @RequestBody GroupRequest request) {
        return ResponseEntity.ok(ApiResponse.success(groupService.updateGroup(id, request), "Group updated successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        groupService.deleteGroup(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Group deleted successfully"));
    }
}
