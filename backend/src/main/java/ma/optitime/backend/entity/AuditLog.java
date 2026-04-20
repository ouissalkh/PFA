package ma.optitime.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.User;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;      // juste l'id, pas de relation

    private String action;    // CREATE, UPDATE, DELETE
    private String entity;    // Group, Major, Department
    private LocalDateTime timestamp;

    @Column(columnDefinition = "TEXT")
    private String details;
}