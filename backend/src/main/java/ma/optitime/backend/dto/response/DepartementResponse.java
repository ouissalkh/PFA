package ma.optitime.backend.dto.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartementResponse {
    private Long id;
    private String name;
    private String code;
}