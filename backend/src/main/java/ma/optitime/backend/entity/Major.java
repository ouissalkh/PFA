package ma.optitime.backend.entity;


import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;



@Entity
@Table(name="majors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Major extends BaseEntity{



    @NotBlank(message = "The name of major is required")
    @Column(nullable = false)
    private String name;

    //@Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private String code;

    @ManyToOne
    @JoinColumn(name="departement_id",nullable = false)
    //@JsonIgnoreProperties("majors") //Avoid infinite loops during JSON conversion
    private Departement departement;

    /*@OneToMany(mappedBy = "major")
    private List<Professor>professors;
    */

    //-------one responsible of major
    /*@OneToOne
    @JoinColumn(name = "chef_major_id")
    private Professor chefMajor;
    */

    //temporaire e vais supprimer apres merge
    @Column(name = "chef_filiere_id")
    private Long chefFiliereId;  // un seul chef

    @PrePersist
    @Override
    public void setCreatedAt() {
        super.setCreatedAt();
    }


}

