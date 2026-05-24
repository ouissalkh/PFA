package ma.optitime.backend.service;

import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.request.AuditLogRequest;
import ma.optitime.backend.dto.request.MajorRequest;
import ma.optitime.backend.dto.request.MajorUpdateRequest;
import ma.optitime.backend.dto.response.MajorResponse;
import ma.optitime.backend.entity.Major; // L'entité renommée
import ma.optitime.backend.exception.*;
import ma.optitime.backend.mapper.MajorMapper;
import ma.optitime.backend.repository.DepartementRepository;
import ma.optitime.backend.repository.MajorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
@RequiredArgsConstructor
public class MajorService implements IMajorService{

    private final MajorRepository majorRepository;
    private final DepartementRepository departementRepository;
    private final MajorMapper majorMapper;
    private final IAuditLogService auditLogService;

    // Retrieve all of majors (Retourne des DTOs)
    public List<MajorResponse> getAllMajors() {
        return majorRepository.findAll()
                .stream()
                .map(majorMapper::toResponse)
                .toList();
    }

    // Create major

    @Override
    @Transactional
    public MajorResponse create(MajorUpdateRequest request) {
        if (majorRepository.existsByCode(request.code()))
            throw new DuplicateMajorException("with code", request.code());
        if (majorRepository.existsByName(request.name()))
            throw new DuplicateMajorException("with name", request.name());

        var departement = departementRepository.findById(request.departementId())
                .orElseThrow(() -> new DepartementNotFoundException(request.departementId()));

        Major major = majorMapper.toEntity(request, departement);
        MajorResponse response = majorMapper.toResponse(majorRepository.save(major));
        auditLogService.createLog(new AuditLogRequest(1L, "CREATE", "Major", "Création: " + request.name()));
        return response;
    }

    // Retrieve by ID (Usage interne - retourne l'entité)
    private Major getMajorById(Long id) {
        return majorRepository.findById(id)
                .orElseThrow(() -> new MajorNotFoundException("Major not found with ID: " + id));
    }

    // Retrieve by ID  (Pour le contrôleur - retourne un DTO)
    public MajorResponse getMajorResponseById(Long id) {
        return majorMapper.toResponse(getMajorById(id));
    }

    // Retrieve by Name (DTO)
    public MajorResponse getMajorResponseByName(String name) {
        Major major = majorRepository.findByName(name)
                .orElseThrow(() -> new MajorNotFoundException("Major not found with Name: " + name));
        return majorMapper.toResponse(major);
    }

    //Retrieve by Code (DTO)
    public MajorResponse getMajorResponseByCode(String code) {
        Major major = majorRepository.findByCode(code)
                .orElseThrow(() -> new MajorNotFoundException("Major not found with Code: " + code));
        return majorMapper.toResponse(major);
    }

    //Update Major
    @Override
    @Transactional
    public MajorResponse updateMajor(Long id, MajorUpdateRequest request) {
        Major major = getMajorById(id);

        if (request.name() != null) {
            if (!major.getName().equals(request.name()) && majorRepository.existsByName(request.name()))
                throw new DuplicateMajorException("with name", request.name());
            major.setName(request.name());
        }
        if (request.code() != null) {
            if (!major.getCode().equals(request.code()) && majorRepository.existsByCode(request.code()))
                throw new DuplicateMajorException("with code", request.code());
            major.setCode(request.code());
        }
        if (request.departementId() != null) {
            var departement = departementRepository.findById(request.departementId())
                    .orElseThrow(() -> new DepartementNotFoundException(request.departementId()));
            major.setDepartement(departement);
        }

        MajorResponse response = majorMapper.toResponse(majorRepository.save(major));
        auditLogService.createLog(new AuditLogRequest(1L, "UPDATE", "Major", "Mise à jour ID: " + id));
        return response;
    }
    // Delete Major
    @Transactional
    public void deleteById(Long id) {

        majorRepository.delete(getMajorById(id));
        auditLogService.createLog(new AuditLogRequest(1L, "DELETE", "Major", "Suppression ID: " + id));
    }
}