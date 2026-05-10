package fluffy_city.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public final class OwnersDTO {
    private Long id;
    private String ownerName;
    private LocalDate ownerBirthDate;

    public OwnersDTO(Long id, String ownerName, LocalDate ownerBirthDate) {
        this.id = id;
        this.ownerName = ownerName;
        this.ownerBirthDate = ownerBirthDate;
    }
}