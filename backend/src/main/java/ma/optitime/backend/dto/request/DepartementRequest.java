package ma.optitime.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record DepartementRequest(
        @NotBlank(message = "Name is required") String name,
        @NotBlank(message = "Code is required") String code
) {}