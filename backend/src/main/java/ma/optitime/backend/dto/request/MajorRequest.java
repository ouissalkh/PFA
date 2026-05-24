package ma.optitime.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MajorRequest(
        @NotBlank(message="The name is required")
        String name,

        @NotBlank(message = "The code is required")
        String code,

        @NotNull(message = "The ID of departement is required")
        Long departementId
) {
}
