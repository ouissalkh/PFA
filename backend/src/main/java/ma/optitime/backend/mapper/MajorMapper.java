package ma.optitime.backend.mapper;

import ma.optitime.backend.dto.response.MajorResponse;
import ma.optitime.backend.entity.Major; // Utilise l'entité Major
import org.springframework.stereotype.Component;

@Component
public class MajorMapper {

    public MajorResponse toResponse(Major major) {
        if (major == null) return null;

        return MajorResponse.builder()
                .id(major.getId_major())
                .name(major.getName())
                .code(major.getCode())
                .departementName(major.getDepartement() != null ?
                        major.getDepartement().getName() : "N/A")
                .build();
    }
}