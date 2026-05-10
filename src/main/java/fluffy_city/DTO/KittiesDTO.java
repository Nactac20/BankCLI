package fluffy_city.DTO;

import fluffy_city.Models.Breed;
import fluffy_city.Models.Color;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Date;

@Data
@NoArgsConstructor
public final class KittiesDTO {
    private Long id;
    private Date birthDate;
    private Breed breed;
    private Color color;
    private String name;
    private Long ownerId;

    public KittiesDTO(Long id, Date birthDate, Breed breed, Color color, String name, Long ownerId) {
        this.id = id;
        this.birthDate = birthDate;
        this.breed = breed;
        this.color = color;
        this.name = name;
        this.ownerId = ownerId;
    }
}