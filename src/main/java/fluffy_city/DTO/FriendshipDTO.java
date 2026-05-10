package fluffy_city.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class FriendshipDTO {

    private Long id;

    @NotNull
    private Long kittiesId;

    @NotNull
    private Long friendId;

    public FriendshipDTO(Long id, Long kittiesId, Long friendId) {
        this.id = id;
        this.kittiesId = kittiesId;
        this.friendId = friendId;
    }
}