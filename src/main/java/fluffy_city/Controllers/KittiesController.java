package fluffy_city.Controllers;

import fluffy_city.DTO.KittiesDTO;
import fluffy_city.Exceptions.ServiceException;
import fluffy_city.Models.Breed;
import fluffy_city.Models.Color;
import fluffy_city.Services.KittiesService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kitties")
@RequiredArgsConstructor
public class KittiesController {
    private final KittiesService kittiesService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public Page<KittiesDTO> getFilteredKitties(
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "breed", required = false) Breed breed,
            @RequestParam(name = "color", required = false) Color color,
            @RequestParam(name = "ownerId", required = false) Long ownerId,
            @PageableDefault(size = 10) Pageable pageable) {
        return kittiesService.findFilteredKitties(name, breed, color, ownerId, pageable);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or @kittiesService.isOwner(#kittyDto.ownerId, authentication.name)")
    public ResponseEntity<?> createKitty(@RequestBody KittiesDTO kittyDto) {
        try {
            kittiesService.create(kittyDto);
            return ResponseEntity.ok().build();
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Access denied: " + e.getMessage());
        }
    }

    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteKitty(@RequestParam("id") Long id) {
        kittiesService.delete(id);
        return ResponseEntity.ok().build();
    }
}