package ma.optitime.backend.mapper;

import ma.optitime.backend.dto.request.MajorRequest;
import ma.optitime.backend.dto.request.MajorUpdateRequest;
import ma.optitime.backend.dto.response.MajorResponse;
import ma.optitime.backend.entity.Departement;
import ma.optitime.backend.entity.Major;
import org.springframework.stereotype.Component;

@Component
public class MajorMapper {

    public Major toEntity(MajorUpdateRequest request, Departement departement) {
        if (request == null) return null;

        Major major = new Major();
        major.setName(request.name());
        major.setCode(request.code());
        major.setDepartement(departement);
        return major;
    }



    public MajorResponse toResponse(Major major) {
        if (major == null) return null;

        return MajorResponse.builder()
                .id(major.getId())
                .name(major.getName())
                .code(major.getCode())
                .departementName(major.getDepartement() != null ?
                        major.getDepartement().getName() : null)
                .createdAt(major.getCreatedAt())
                .updateAt(major.getUpdatedAt())
                .build();
    }
}