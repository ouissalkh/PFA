package ma.optitime.backend.dto.response;

public record GroupResponse(
        Long id,
        String name,
        int size,
        String majorName,
        String parentName
) {}