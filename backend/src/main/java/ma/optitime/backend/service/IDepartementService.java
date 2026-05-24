package ma.optitime.backend.service;

import ma.optitime.backend.dto.request.DepartementRequest;
import ma.optitime.backend.dto.request.DepartementUpdateRequest;
import ma.optitime.backend.dto.response.DepartementResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IDepartementService {
    Page<DepartementResponse> getAll(Pageable pageable);
    DepartementResponse getById(Long id);
    DepartementResponse create(DepartementRequest request);
    DepartementResponse update(Long id, DepartementUpdateRequest request);
    void delete(Long id);
    void deleteAll();
}
