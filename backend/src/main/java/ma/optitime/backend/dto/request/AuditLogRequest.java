package ma.optitime.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record AuditLogRequest(


        @NotNull(message = "UserId is required")
        @Positive
        Long userId,

        @NotBlank(message = "Action is required")
        @Size(max = 100, message = "Action must not exceed 100 characters")
        String action,

        @NotBlank(message = "Entity is required")
        @Size(max = 100, message = "Entity must not exceed 100 characters")
        String entity,

        @Size(max = 500, message = "Details must not exceed 500 characters")
        String details // optionnel
) {}