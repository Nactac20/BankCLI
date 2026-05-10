package fluffy_city.Models;

import jakarta.persistence.*;
import lombok.*;
import java.sql.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "kitties")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Kitties {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "kittik_name", nullable = false)
    private String name;

    @Column(name = "kittik_birthday", nullable = false)
    private Date birthDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "kittik_breed", nullable = false, columnDefinition = "varchar(255)")
    private Breed breed;

    @Enumerated(EnumType.STRING)
    @Column(name = "kittik_color", nullable = false, columnDefinition = "varchar(255)")
    private Color color;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private Owners owner;

    @OneToMany(mappedBy = "kitty", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Set<Friendship> friendships = new HashSet<>();

    public void addFriend(Kitties friend) {
        Friendship friendship = new Friendship(this, friend);
        friendships.add(friendship);
    }

    public void removeFriend(Kitties friend) {
        friendships.removeIf(f -> f.getFriend().equals(friend));
    }
}