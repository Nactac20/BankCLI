package fluffy_city.Controllers;

import fluffy_city.DTO.OwnersDTO;
import fluffy_city.Models.Owners;
import fluffy_city.Services.OwnersService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/owners")
@RequiredArgsConstructor
public class OwnersController {
    private final OwnersService ownersService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Owners> getAll() {
        return ownersService.getAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public void create(@RequestBody OwnersDTO ownerDto) {
        ownersService.create(ownerDto);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Owners getById(@PathVariable Long id) {
        return ownersService.getById(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        ownersService.delete(id);
    }
}