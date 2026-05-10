package fluffy_city.Services;

import fluffy_city.DTO.OwnersDTO;
import fluffy_city.Models.Owners;
import fluffy_city.Repositories.OwnersRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OwnersService {
    private final OwnersRepository ownersRepository;
    private final ModelMapper modelMapper;

    public List<Owners> getAll() {
        return ownersRepository.findAll();
    }

    public void create(OwnersDTO ownerDto) {
        Owners owner = modelMapper.map(ownerDto, Owners.class);
        ownersRepository.save(owner);
    }

    public Owners getById(Long id) {
        return ownersRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        ownersRepository.deleteById(id);
    }
}