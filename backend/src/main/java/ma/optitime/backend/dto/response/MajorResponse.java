package ma.optitime.backend.dto.response;

import lombok.Builder;

@Builder
public record MajorResponse(
        Long id,
        String name,
        String code,
        String departementName
) {}
