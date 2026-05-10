package fluffy_city.Controllers;

import fluffy_city.DTO.FriendshipDTO;
import fluffy_city.Services.FriendshipService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/friendships")
@RequiredArgsConstructor
public class FriendshipController {
    private final FriendshipService friendshipService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public void create(@RequestBody FriendshipDTO friendshipDto) {
        friendshipService.create(friendshipDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        friendshipService.delete(id);
    }

    @GetMapping("/exists")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public boolean exists(
            @RequestParam("kittyId") Long kittyId,
            @RequestParam("friendId") Long friendId) {
        return friendshipService.exists(kittyId, friendId);
    }
}