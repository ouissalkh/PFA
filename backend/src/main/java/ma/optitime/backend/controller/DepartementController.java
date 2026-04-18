package ma.optitime.backend.controller;

import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.request.DepartementRequest;
import ma.optitime.backend.dto.response.DepartementResponse;
import ma.optitime.backend.service.DepartementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departements")
@RequiredArgsConstructor
public class DepartementController {

    private final DepartementService departementService;

    @GetMapping
    public ResponseEntity<List<DepartementResponse>> getAll() {
        return ResponseEntity.ok(departementService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartementResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(departementService.getById(id));
    }

    @PostMapping
    public ResponseEntity<DepartementResponse> create(@RequestBody DepartementRequest request) {
        return ResponseEntity.ok(departementService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartementResponse> update(@PathVariable Long id, @RequestBody DepartementRequest request) {
        return ResponseEntity.ok(departementService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        departementService.delete(id);
        return ResponseEntity.noContent().build();
    }
}