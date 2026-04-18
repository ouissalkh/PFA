package ma.optitime.backend.repository;

import ma.optitime.backend.entity.Departement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartementRepository extends JpaRepository<Departement, Long> {}
