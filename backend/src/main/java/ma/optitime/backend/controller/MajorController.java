package ma.optitime.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.ApiResponse;
import ma.optitime.backend.dto.request.MajorRequest;
import ma.optitime.backend.dto.request.MajorUpdateRequest;
import ma.optitime.backend.dto.response.MajorResponse;
import ma.optitime.backend.service.IMajorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/majors")
@RequiredArgsConstructor
public class MajorController {

    private final IMajorService majorService;

    // Get All Majors
    @GetMapping
    public ResponseEntity<ApiResponse<List<MajorResponse>>> getAllMajors() {
        return ResponseEntity.ok(ApiResponse.success(majorService.getAllMajors(), "SUCCESS"));
    }

    // Create a new major
    @PostMapping
    public ResponseEntity<ApiResponse<MajorResponse>> createMajor(@Valid @RequestBody MajorUpdateRequest request) {
        MajorResponse response = majorService.create(request);
        return new ResponseEntity<>(ApiResponse.success(response, "Major Created Successfully"), HttpStatus.CREATED);
    }

    // Delete major
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteMajor(@PathVariable Long id) {
        majorService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Major Deleted Successfully"));
    }

    // Rtrieve by ID
    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse<MajorResponse>> getMajorById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(majorService.getMajorResponseById(id), "Major Found"));
    }

    // Retrieve by name
    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse<MajorResponse>> getMajorByName(@PathVariable String name) {
        return ResponseEntity.ok(ApiResponse.success(majorService.getMajorResponseByName(name), "Major Found"));
    }

    // Retrieve by Code (Enum)
    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<MajorResponse>> getMajorByCode(@PathVariable String code) {
        return ResponseEntity.ok(ApiResponse.success(majorService.getMajorResponseByCode(code), "Major Found"));
    }

    // update a Major
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<MajorResponse>> updateMajor(@PathVariable Long id, @Valid @RequestBody MajorUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.success(majorService.updateMajor(id, request), "Major Updated Successfully"));
    }
}