package ma.optitime.backend.dto.response;

import java.time.Instant;

public record GroupResponse(
        Long id,
        String name,
        int size,
        String majorName,
        String parentName,
        Instant createdAt,
        Instant updateAt
) {}