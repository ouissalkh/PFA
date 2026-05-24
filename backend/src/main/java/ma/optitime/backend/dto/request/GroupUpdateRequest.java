package ma.optitime.backend.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record GroupUpdateRequest(
        @Size(min = 1, max = 100,message = "Name cannot be empty") String name,

        @Min(value = 1, message = "Size must be at least 1")
        Integer size,

        Long majorId,

        Long parentId
) {
}
