package ma.optitime.backend.mapper;

import ma.optitime.backend.dto.request.DepartementRequest;
import ma.optitime.backend.dto.request.DepartementUpdateRequest;
import ma.optitime.backend.dto.response.DepartementResponse;
import ma.optitime.backend.entity.Departement;
import org.springframework.stereotype.Component;

@Component
public class DepartementMapper {

    public Departement toEntity(DepartementRequest request) {
        if (request == null) return null;

        return Departement.builder()
                .name(request.name())
                .code(request.code())
                .build();
    }

    public void updateEntity(Departement departement, DepartementUpdateRequest request) {
        if (departement == null || request == null) return;

        if (request.name() != null) departement.setName(request.name());
        if (request.code() != null) departement.setCode(request.code());
    }

    public DepartementResponse toResponse(Departement departement) {
        if (departement == null) return null;

        return DepartementResponse.builder()
                .id(departement.getId())
                .name(departement.getName())
                .code(departement.getCode())
                .createdAt(departement.getCreatedAt())
                .updateAt(departement.getUpdatedAt())
                .build();
    }
}