package ma.optitime.backend.dto.response;

import lombok.Builder;

import java.time.Instant;

@Builder
public record MajorResponse(
        Long id,
        String name,
        String code,
        String departementName,
        Instant createdAt,
        Instant updateAt
) {}
