package ma.optitime.backend.dto.response;

import lombok.Builder;

import java.time.Instant;

@Builder


public record DepartementResponse(
        Long id,
        String name,
        String code,
        Instant createdAt,
        Instant updateAt
) {}