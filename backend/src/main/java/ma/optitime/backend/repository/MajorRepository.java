package ma.optitime.backend.repository;

import ma.optitime.backend.entity.Major; // Import de la nouvelle entité Major
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MajorRepository extends JpaRepository<Major, Long> {

    // Méthode pour lister tous les majors d'un département spécifique
    // Spring Data JPA fera le lien automatiquement avec le champ "departement" et son "id"
    List<Major> findByDepartement_Id(Long departementId);

    // Trouver un major par son code (Enum)
    Optional<Major> findByCode(String code);

    // Trouver un major par son nom
    Optional<Major> findByName(String name);

    boolean existsByName(String name);
    boolean existsByCode(String code);
}