package Models;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "friendships")
public class Friendship {
    @Id
    @Basic
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kitties_id")
    private Kitties kitties;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "friend_id")
    private Kitties friend;

    public Friendship() {}

    public Friendship(Kitties kitties, Kitties friend) {
        this.kitties = kitties;
        this.friend = friend;
    }

    public Long getId() { return id; }
    public Kitties getKitties() { return kitties; }
    public void setKitties(Kitties kitties) { this.kitties = kitties; }
    public Kitties getFriend() { return friend; }
    public void setFriend(Kitties friend) { this.friend = friend; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Friendship that = (Friendship) o;
        return Objects.equals(kitties, that.kitties) &&
                Objects.equals(friend, that.friend);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kitties, friend);
    }
}