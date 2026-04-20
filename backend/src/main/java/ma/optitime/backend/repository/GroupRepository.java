package ma.optitime.backend.repository;

import ma.optitime.backend.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
    // Check if a group with the same name already exists
    boolean existsByName(String name);
}