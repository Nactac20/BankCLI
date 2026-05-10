package fluffy_city.Repositories;

import fluffy_city.Models.Friendship;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FriendshipRepository extends JpaRepository<Friendship, Long> {
    boolean existsByKittyIdAndFriendId(Long kittyId, Long friendId);
}