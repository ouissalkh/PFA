package ma.optitime.backend.service;

import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.request.AuditLogRequest;
import ma.optitime.backend.dto.request.DepartementRequest;
import ma.optitime.backend.dto.request.DepartementUpdateRequest;
import ma.optitime.backend.dto.response.DepartementResponse;
import ma.optitime.backend.entity.Departement;
import ma.optitime.backend.exception.DepartementNotFoundException;
import ma.optitime.backend.exception.DuplicateDepartementException;
import ma.optitime.backend.mapper.DepartementMapper;
import ma.optitime.backend.repository.DepartementRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DepartementService implements IDepartementService {

    private final DepartementRepository departementRepository;
    private final DepartementMapper departementMapper;
    private final IAuditLogService auditLogService;

    @Override
    public Page<DepartementResponse> getAll(Pageable pageable) {
        return departementRepository.findAll(pageable)
                .map(departementMapper::toResponse);
    }

    @Override
    public DepartementResponse getById(Long id) {
        return departementMapper.toResponse(
                departementRepository.findById(id)
                        .orElseThrow(() -> new DepartementNotFoundException(id)));
    }

    @Transactional
    @Override
    public DepartementResponse create(DepartementRequest request) {
        boolean codeExists = departementRepository.existsByCode(request.code());
        boolean nameExists = departementRepository.existsByName(request.name());

        if (codeExists && nameExists) {
            throw new DuplicateDepartementException("with code and name", request.code() + " / " + request.name());
        }
        if (codeExists) {
            throw new DuplicateDepartementException("with code", request.code());
        }
        if (nameExists) {
            throw new DuplicateDepartementException("with name", request.name());
        }

//        return departementMapper.toResponse(
//                departementRepository.save(departementMapper.toEntity(request)));
        DepartementResponse response = departementMapper.toResponse(
                departementRepository.save(departementMapper.toEntity(request)));
        auditLogService.createLog(new AuditLogRequest(1L, "CREATE", "Departement", "Création: " + request.name()));
        return response;
    }


    @Transactional
    @Override
    public DepartementResponse update(Long id, DepartementUpdateRequest request) {
        Departement departement = departementRepository.findById(id)
                .orElseThrow(() -> new DepartementNotFoundException(id));
        departementMapper.updateEntity(departement, request);
        //return departementMapper.toResponse(departementRepository.save(departement));
        DepartementResponse response = departementMapper.toResponse(departementRepository.save(departement));
        auditLogService.createLog(new AuditLogRequest(1L, "UPDATE", "Departement", "Mise à jour ID: " + id));
        return response;
    }

    //delete by id
    @Transactional
    @Override
    public void delete(Long id) {
        if (!departementRepository.existsById(id)) {
            throw new DepartementNotFoundException(id);
        }
        departementRepository.deleteById(id);
        auditLogService.createLog(new AuditLogRequest(1L, "DELETE", "Departement", "Suppression ID: " + id));
    }

    //delete all
    @Transactional
    @Override
    public void deleteAll() {
        long count = departementRepository.count();
        departementRepository.deleteAll();
        auditLogService.createLog(new AuditLogRequest(
                1L, "DELETE_ALL", "Departement",
                "Suppression de tous les départements. Total supprimé: " + count
        ));
    }

}