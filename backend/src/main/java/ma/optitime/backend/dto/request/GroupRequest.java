package ma.optitime.backend.dto.request;

import jakarta.validation.constraints.*;

public record GroupRequest(
        @NotBlank String name,
        @Min(1) int size,
        @NotNull Long majorId,
        Long parentId  // nullable si groupe racine
) {}