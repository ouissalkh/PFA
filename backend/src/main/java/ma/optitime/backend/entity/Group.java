
package ma.optitime.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import ma.optitime.backend.entity.Major;

@Entity
@Table(name = "groups_table")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Group extends BaseEntity {


    private String name; // Consistent with DTO
    private int size;    // Consistent with DTO

    @ManyToOne
    @JoinColumn(name = "major_id")
    private Major major;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Group parentGroup; //GI3A pointe vers GI3

    @PrePersist
    @Override
    public void setCreatedAt() {
        super.setCreatedAt();
    }
}

