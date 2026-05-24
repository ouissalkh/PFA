package ma.optitime.backend.service;

import ma.optitime.backend.dto.request.MajorRequest;
import ma.optitime.backend.dto.request.MajorUpdateRequest;
import ma.optitime.backend.dto.response.MajorResponse;
import ma.optitime.backend.entity.Major;

import java.util.List;

public interface IMajorService {
    List<MajorResponse> getAllMajors();
    MajorResponse create(MajorUpdateRequest request);
    MajorResponse getMajorResponseById(Long id);
    MajorResponse getMajorResponseByName(String name);
    MajorResponse getMajorResponseByCode(String code);
    MajorResponse updateMajor(Long id, MajorUpdateRequest request);
    void deleteById(Long id);

}

