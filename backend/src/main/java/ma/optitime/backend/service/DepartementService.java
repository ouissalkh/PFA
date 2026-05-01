package ma.optitime.backend.service;

import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.request.DepartementRequest;
import ma.optitime.backend.dto.response.DepartementResponse;
import ma.optitime.backend.entity.Departement;
import ma.optitime.backend.exception.DepartementNotFoundException;
import ma.optitime.backend.mapper.DepartementMapper;
import ma.optitime.backend.repository.DepartementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartementService implements  IDepartementService {

    private final DepartementRepository departementRepository;
    private final DepartementMapper departementMapper;

    @Override
    public List<DepartementResponse> getAll() {
        return departementRepository.findAll()
                .stream().map(departementMapper::toResponse).toList();
    }

    @Override
    public DepartementResponse getById(Long id) {
        return departementMapper.toResponse(
                departementRepository.findById(id)
                        .orElseThrow(() -> new DepartementNotFoundException(id)));
    }

    @Override
    public DepartementResponse create(DepartementRequest request) {
        return departementMapper.toResponse(
                departementRepository.save(departementMapper.toEntity(request)));
    }

    @Override
    public DepartementResponse update(Long id, DepartementRequest request) {
        Departement departement = departementRepository.findById(id)
                .orElseThrow(() -> new DepartementNotFoundException(id));
        departement.setName(request.getName());
        departement.setCode(request.getCode());
        return departementMapper.toResponse(departementRepository.save(departement));
    }

    @Override
    public void delete(Long id) {
        if (!departementRepository.existsById(id))
            throw new DepartementNotFoundException(id);
        departementRepository.deleteById(id);
    }
}