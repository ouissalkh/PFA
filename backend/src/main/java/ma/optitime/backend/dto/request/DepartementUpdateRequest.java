package ma.optitime.backend.dto.request;

import jakarta.validation.constraints.Size;

//  si name est fourni, il ne doit pas être vide
public record DepartementUpdateRequest(
        @Size(min = 1,max = 100, message = "Name cannot be empty") String name,
        @Size(min = 1,max = 10, message = "Code cannot exceed 10 characters") String code
) {}