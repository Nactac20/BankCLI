package Services;

import fluffy_city.DTO.KittiesDTO;
import fluffy_city.Models.*;
import fluffy_city.Repositories.KittiesRepository;
import fluffy_city.Services.KittiesService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@Transactional
class KittiesServiceTest {

    @Mock
    private KittiesRepository kittiesRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private KittiesService kittiesService;

    @Test
    void testGetById() {
        Kitties kitty = new Kitties();
        kitty.setId(1L);
        kitty.setName("Whiskers");

        when(kittiesRepository.findById(1L)).thenReturn(Optional.of(kitty));
        Kitties result = kittiesService.getById(1L);

        assertNotNull(result);
        assertEquals("Whiskers", result.getName());
        verify(kittiesRepository, times(1)).findById(1L);
    }

    @Test
    void testCreate() {
        Long ownerId = 1L;
        Owners owner = new Owners();
        owner.setId(ownerId);

        KittiesDTO dto = new KittiesDTO(
                1L,
                Date.valueOf("2020-01-01"),
                Breed.SIAMESE,
                Color.BLACK,
                "Whiskers",
                ownerId
        );

        Kitties expectedKitty = new Kitties();
        expectedKitty.setId(1L);
        expectedKitty.setName("Whiskers");
        expectedKitty.setBirthDate(Date.valueOf("2020-01-01"));
        expectedKitty.setBreed(Breed.SIAMESE);
        expectedKitty.setColor(Color.BLACK);
        expectedKitty.setOwner(owner);

        when(modelMapper.map(dto, Kitties.class)).thenReturn(expectedKitty);
        when(kittiesRepository.save(expectedKitty)).thenReturn(expectedKitty);

        kittiesService.create(dto);

        verify(modelMapper, times(1)).map(dto, Kitties.class);
        verify(kittiesRepository, times(1)).save(expectedKitty);

        verify(modelMapper).map(dto, Kitties.class);
        assert expectedKitty.getOwner() != null;
        assert expectedKitty.getOwner().getId().equals(ownerId);
    }

    @Test
    void testFindFilteredKitties() {
        Kitties kitty = new Kitties();
        kitty.setId(1L);
        kitty.setName("Whiskers");

        KittiesDTO kittyDTO = new KittiesDTO(
                1L,
                Date.valueOf("2020-01-01"),
                Breed.SIAMESE,
                Color.BLACK,
                "Whiskers",
                1L
        );

        Page<Kitties> kittiesPage = new PageImpl<>(Collections.singletonList(kitty));

        when(kittiesRepository.findAll((Example<Kitties>) any(), any(Pageable.class))).thenReturn(kittiesPage);
        when(modelMapper.map(kitty, KittiesDTO.class)).thenReturn(kittyDTO);

        Page<KittiesDTO> result = kittiesService.findFilteredKitties(
                "Whiskers", Breed.SIAMESE, Color.BLACK, 1L, PageRequest.of(0, 10));

        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        assertEquals("Whiskers", result.getContent().get(0).getName());

        verify(kittiesRepository).findAll((Example<Kitties>) any(), any(Pageable.class));
        verify(modelMapper).map(kitty, KittiesDTO.class);
    }

    @Test
    void testDelete() {
        kittiesService.delete(1L);
        verify(kittiesRepository, times(1)).deleteById(1L);
    }
}