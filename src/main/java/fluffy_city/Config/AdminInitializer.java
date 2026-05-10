package fluffy_city.Config;

import fluffy_city.Services.UserService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AdminInitializer {
    private final UserService userService;

    @PostConstruct
    public void init() {
        try {
            userService.createAdminUser();
        } catch (DataAccessException e) {
            log.error("Failed to create admin user. Database tables might not be created yet.", e);
        }
    }
}