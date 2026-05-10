package fluffy_city.Repositories;

import fluffy_city.Models.Kitties;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface KittiesRepository extends JpaRepository<Kitties, Long>, JpaSpecificationExecutor<Kitties> {
    boolean existsByIdAndOwnerUserUsername(Long id, String username);
}
