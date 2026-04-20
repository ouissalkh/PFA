package ma.optitime.backend.service;

import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.request.MajorRequest;
import ma.optitime.backend.dto.response.MajorResponse;
import ma.optitime.backend.entity.Major; // L'entité renommée
import ma.optitime.backend.entity.enums.CodeMajor;
import ma.optitime.backend.exception.MajorNotFoundException;
import ma.optitime.backend.mapper.MajorMapper;
import ma.optitime.backend.repository.DepartementRepository;
import ma.optitime.backend.repository.MajorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MajorService {

    private final MajorRepository majorRepository;
    private final DepartementRepository departementRepository;
    private final MajorMapper majorMapper;

    // 1. Récupérer tous les Majors (Retourne des DTOs)
    public List<MajorResponse> getAllMajors() {
        return majorRepository.findAll()
                .stream()
                .map(majorMapper::toResponse)
                .collect(Collectors.toList());
    }

    // 2. Créer un Major
    @Transactional
    public MajorResponse create(MajorRequest request) {
        var departement = departementRepository.findById(request.departementId())
                .orElseThrow(() -> new RuntimeException("Departement not found !"));

        Major major = Major.builder()
                .name(request.name())
                .code(request.code())
                .departement(departement)
                .build();

        Major savedMajor = majorRepository.save(major);
        return majorMapper.toResponse(savedMajor);
    }

    // 3. Récupérer par ID (Usage interne - retourne l'entité)
    public Major getMajorById(Long id) {
        return majorRepository.findById(id)
                .orElseThrow(() -> new MajorNotFoundException("Major not found with ID: " + id));
    }

    // 4. Récupérer par ID (Pour le contrôleur - retourne un DTO)
    public MajorResponse getMajorResponseById(Long id) {
        return majorMapper.toResponse(getMajorById(id));
    }

    // 5. Récupérer par Nom (DTO)
    public MajorResponse getMajorResponseByName(String name) {
        Major major = majorRepository.findByName(name)
                .orElseThrow(() -> new MajorNotFoundException("Major not found with Name: " + name));
        return majorMapper.toResponse(major);
    }

    // 6. Récupérer par Code (DTO)
    public MajorResponse getMajorResponseByCode(CodeMajor code) {
        Major major = majorRepository.findByCode(code)
                .orElseThrow(() -> new MajorNotFoundException("Major not found with Code: " + code));
        return majorMapper.toResponse(major);
    }

    // 7. Mettre à jour un Major
    @Transactional
    public MajorResponse updateMajor(Long id, MajorRequest request) {
        Major savedMajor = getMajorById(id);

        var departement = departementRepository.findById(request.departementId())
                .orElseThrow(() -> new RuntimeException("Departement not found !"));

        savedMajor.setName(request.name());
        savedMajor.setCode(request.code());
        savedMajor.setDepartement(departement);

        return majorMapper.toResponse(majorRepository.save(savedMajor));
    }

    // 8. Supprimer un Major
    @Transactional
    public void deleteById(Long id) {
        if (!majorRepository.existsById(id)) {
            throw new MajorNotFoundException("Major not found !");
        }
        majorRepository.deleteById(id);
    }
}