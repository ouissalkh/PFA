package ma.optitime.backend.repository;

import ma.optitime.backend.entity.Departement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartementRepository extends JpaRepository<Departement, Long> {
    boolean existsByCode(String code); //verify if the code of departement alreary exists
    boolean existsByName(String name);
}
