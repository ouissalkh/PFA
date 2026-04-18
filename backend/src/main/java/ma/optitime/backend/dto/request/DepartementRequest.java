package ma.optitime.backend.dto.request;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartementRequest {
    private String name;
    private String code;
}