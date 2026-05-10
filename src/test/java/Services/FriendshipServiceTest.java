package Services;

import fluffy_city.DTO.FriendshipDTO;
import fluffy_city.Models.Friendship;
import fluffy_city.Repositories.FriendshipRepository;
import fluffy_city.Services.FriendshipService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.transaction.annotation.Transactional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@Transactional
class FriendshipServiceTest {

    @Mock
    private FriendshipRepository friendshipRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private FriendshipService friendshipService;

    @Test
    void testCreate() {
        FriendshipDTO dto = new FriendshipDTO(1L, 1L, 2L);
        Friendship friendship = new Friendship();

        when(modelMapper.map(dto, Friendship.class)).thenReturn(friendship);
        when(friendshipRepository.save(friendship)).thenReturn(friendship);
        friendshipService.create(dto);

        verify(modelMapper, times(1)).map(dto, Friendship.class);
        verify(friendshipRepository, times(1)).save(friendship);
    }

    @Test
    void testDelete() {
        friendshipService.delete(1L);
        verify(friendshipRepository, times(1)).deleteById(1L);
    }
}