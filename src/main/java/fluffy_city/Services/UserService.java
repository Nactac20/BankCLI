package fluffy_city.Services;

import fluffy_city.Models.Owners;
import fluffy_city.Models.Role;
import fluffy_city.Models.User;
import fluffy_city.Repositories.UserRepository;
import fluffy_city.Repositories.OwnersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final OwnersRepository ownersRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    public void createAdminUser() {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin"))
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(admin);
        }
    }

    public void createUser(String username, String password, Long ownerId) {
        Owners owner = ownerId != null ? ownersRepository.findById(ownerId).orElse(null) : null;

        User user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .role(Role.USER)
                .owner(owner)
                .build();

        userRepository.save(user);

        if (owner != null) {
            owner.setUser(user);
            ownersRepository.save(owner);
        }
    }
}
