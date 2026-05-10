package fluffy_city.Services;

import fluffy_city.DTO.FriendshipDTO;
import fluffy_city.Exceptions.ServiceException;
import fluffy_city.Models.Friendship;
import fluffy_city.Repositories.FriendshipRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FriendshipService {
    private final FriendshipRepository friendshipRepository;
    private final ModelMapper modelMapper;

    public void create(FriendshipDTO friendshipDto) throws ServiceException {
        try {
            Friendship friendship = modelMapper.map(friendshipDto, Friendship.class);
            friendshipRepository.save(friendship);
        } catch (Exception e) {
            throw new ServiceException("Failed to create friendship", e);
        }
    }

    public void delete(Long id) throws ServiceException {
        try {
            friendshipRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Failed to delete friendship with ID: " + id, e);
        }
    }

    public boolean exists(Long kittyId, Long friendId) throws ServiceException {
        try {
            return friendshipRepository.existsByKittyIdAndFriendId(kittyId, friendId) ||
                    friendshipRepository.existsByKittyIdAndFriendId(friendId, kittyId);
        } catch (Exception e) {
            throw new ServiceException(
                    "Failed to check friendship between kitties: " + kittyId + " and " + friendId, e);
        }
    }
}