package ma.optitime.backend.service;

import ma.optitime.backend.dto.request.DepartementRequest;
import ma.optitime.backend.dto.response.DepartementResponse;

import java.util.List;

public interface IDepartementService {
    List<DepartementResponse> getAll();
    DepartementResponse getById(Long id);
    DepartementResponse create(DepartementRequest request);
    DepartementResponse update(Long id ,DepartementRequest request);
    void delete(Long id);
}
