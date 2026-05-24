package ma.optitime.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.ApiResponse;
import ma.optitime.backend.dto.request.DepartementRequest;
import ma.optitime.backend.dto.request.DepartementUpdateRequest;
import ma.optitime.backend.dto.response.DepartementResponse;
import ma.optitime.backend.service.IDepartementService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departements")
@RequiredArgsConstructor
public class DepartementController {

    private final IDepartementService departementService;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<DepartementResponse>>> getAll(
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(departementService.getAll(pageable), "..."));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartementResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(departementService.getById(id), "Departement found"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DepartementResponse>> create(
            @Valid @RequestBody DepartementRequest request) {
        return new ResponseEntity<>(ApiResponse.success(departementService.create(request), "Departement created successfully"), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartementResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody DepartementUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.success(departementService.update(id, request), "Departement updated successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        departementService.delete(id);
        return new ResponseEntity<>(ApiResponse.<Void>success(null, "Departement deleted successufly"), HttpStatus.OK);
    }

    //delete All
    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAll() {
        departementService.deleteAll();
        return new ResponseEntity<>(ApiResponse.<Void>success(null, " All Departement deleted successufly"), HttpStatus.OK);
    }
}