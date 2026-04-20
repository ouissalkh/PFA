<<<<<<< HEAD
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
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // Consistent with DTO
    private int size;    // Consistent with DTO

    @ManyToOne
    @JoinColumn(name = "major_id")
    private Major major;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Group parentGroup; //GI3A pointe vers GI3
}
||||||| 289702f
=======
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
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // Consistent with DTO
    private int size;    // Consistent with DTO

    @ManyToOne
    @JoinColumn(name = "major_id")
    private Major major;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Group parentGroup;
}
>>>>>>> feature/group
