package fluffy_city.Repositories;

import fluffy_city.Models.Owners;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnersRepository extends JpaRepository<Owners, Long> {
}