package ma.optitime.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.ApiResponse;
import ma.optitime.backend.dto.request.DepartementRequest;
import ma.optitime.backend.dto.response.DepartementResponse;
import ma.optitime.backend.service.DepartementService;
import ma.optitime.backend.service.IDepartementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departements")
@RequiredArgsConstructor
public class DepartementController {

    private final DepartementService departementService;
    private final IDepartementService iDepartementService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartementResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(departementService.getAll(), "Departements retrieved successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartementResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(departementService.getById(id), "Departement found"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DepartementResponse>> create(@Valid @RequestBody DepartementRequest request) {
        return new ResponseEntity<>(ApiResponse.success(departementService.create(request), "Departement created successfully"), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartementResponse>> update(@PathVariable Long id, @Valid @RequestBody DepartementRequest request) {
        return ResponseEntity.ok(ApiResponse.success(departementService.update(id, request), "Departement updated successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        departementService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null,"Departement deleted successfully"));
    }
}