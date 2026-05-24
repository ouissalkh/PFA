package ma.optitime.backend.dto.request;

import jakarta.validation.constraints.Size;

public record MajorUpdateRequest (
        @Size(min = 1,max = 50, message = "Name cannot be empty") String name,
        @Size(min = 1,max = 20, message = "Code cannot be empty") String code,
        Long departementId
){
}
