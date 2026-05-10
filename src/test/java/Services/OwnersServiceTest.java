package Services;

import fluffy_city.DTO.OwnersDTO;
import fluffy_city.Models.Owners;
import fluffy_city.Repositories.OwnersRepository;
import fluffy_city.Services.OwnersService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@Transactional
class OwnersServiceTest {

    @Mock
    private OwnersRepository ownersRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private OwnersService ownersService;

    @Test
    void testGetAll() {
        Owners owner1 = new Owners();
        owner1.setName("John");
        Owners owner2 = new Owners();
        owner2.setName("Jane");

        when(ownersRepository.findAll()).thenReturn(Arrays.asList(owner1, owner2));
        List<Owners> result = ownersService.getAll();

        assertEquals(2, result.size());
        verify(ownersRepository, times(1)).findAll();
    }

    @Test
    void testCreate() {
        OwnersDTO dto = new OwnersDTO(1L, "John", LocalDate.of(1990, 1, 1));
        Owners owner = new Owners();
        owner.setName("John");

        when(modelMapper.map(dto, Owners.class)).thenReturn(owner);
        when(ownersRepository.save(owner)).thenReturn(owner);
        ownersService.create(dto);

        verify(modelMapper, times(1)).map(dto, Owners.class);
        verify(ownersRepository, times(1)).save(owner);
    }

    @Test
    void testGetById() {
        Owners owner = new Owners();
        owner.setId(1L);
        owner.setName("John");

        when(ownersRepository.findById(1L)).thenReturn(Optional.of(owner));
        Owners result = ownersService.getById(1L);

        assertNotNull(result);
        assertEquals("John", result.getName());
        verify(ownersRepository, times(1)).findById(1L);
    }
}