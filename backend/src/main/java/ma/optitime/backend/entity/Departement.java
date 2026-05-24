package ma.optitime.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "departements")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Departement extends BaseEntity {


    private String name;
    private String code;
    @PrePersist
    @Override
    public void setCreatedAt() {
        super.setCreatedAt();
    }
}