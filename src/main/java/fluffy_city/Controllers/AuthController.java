package fluffy_city.Controllers;

import fluffy_city.Services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam(required = false) Long ownerId) {
        userService.createUser(username, password, ownerId);
        return ResponseEntity.ok("User registered successfully");
    }
}