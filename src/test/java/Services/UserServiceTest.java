package Services;

import fluffy_city.Models.Owners;
import fluffy_city.Models.Role;
import fluffy_city.Models.User;
import fluffy_city.Repositories.OwnersRepository;
import fluffy_city.Repositories.UserRepository;
import fluffy_city.Services.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private OwnersRepository ownersRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void loadUserByUsername_UserExists_ReturnsUser() {
        User user = new User();
        user.setUsername("testuser");
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));

        assertNotNull(userService.loadUserByUsername("testuser"));
    }

    @Test
    void loadUserByUsername_UserNotExists_ThrowsException() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class, () -> {
            userService.loadUserByUsername("testuser");
        });
    }

    @Test
    void createAdminUser_AdminNotExists_CreatesAdmin() {
        when(userRepository.findByUsername("admin")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("admin")).thenReturn("encodedPassword");

        userService.createAdminUser();

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void createUser_WithOwner_SavesUserAndOwner() {
        Owners owner = new Owners();
        owner.setId(1L);
        when(ownersRepository.findById(1L)).thenReturn(Optional.of(owner));
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");

        userService.createUser("testuser", "password", 1L);

        verify(userRepository, times(1)).save(any(User.class));
        verify(ownersRepository, times(1)).save(any(Owners.class));
    }
}