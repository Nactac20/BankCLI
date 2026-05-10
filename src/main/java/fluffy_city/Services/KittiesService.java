package fluffy_city.Services;

import fluffy_city.DTO.KittiesDTO;
import fluffy_city.Exceptions.ServiceException;
import fluffy_city.Models.Breed;
import fluffy_city.Models.Kitties;
import fluffy_city.Models.Color;
import fluffy_city.Models.Owners;
import fluffy_city.Repositories.KittiesRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KittiesService {
    private final KittiesRepository kittiesRepository;
    private final ModelMapper modelMapper;

    public Page<KittiesDTO> findFilteredKitties(
            String name, Breed breed, Color color, Long ownerId, Pageable pageable) {

        Kitties example = new Kitties();
        example.setName(name);
        example.setBreed(breed);
        example.setColor(color);

        if (ownerId != null) {
            Owners owner = new Owners();
            owner.setId(ownerId);
            example.setOwner(owner);
        }

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withMatcher("name", match -> match.contains().ignoreCase());

        return kittiesRepository.findAll(Example.of(example, matcher), pageable)
                .map(kitty -> modelMapper.map(kitty, KittiesDTO.class));
    }

    public void create(KittiesDTO kittyDto) throws ServiceException {
        try {
            Kitties kitty = modelMapper.map(kittyDto, Kitties.class);
            kittiesRepository.save(kitty);
        } catch (Exception e) {
            throw new ServiceException("Failed to create kitty", e);
        }
    }

    public boolean isOwner(Long kittyId, String username) throws ServiceException {
        try {
            if (kittyId == null || username == null) {
                throw new ServiceException("Kitty ID and username cannot be null");
            }
            return kittiesRepository.existsByIdAndOwnerUserUsername(kittyId, username);
        } catch (Exception e) {
            throw new ServiceException("Ownership verification failed for kitty: " + kittyId, e);
        }
    }

    public Kitties getById(Long id) {
        return kittiesRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        kittiesRepository.deleteById(id);
    }
}