package Models;

import jakarta.persistence.*;
import java.sql.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "kitties")
public class Kitties {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Basic
    @Column(name = "kittik_name")
    private String name;
    @Basic
    @Column(name = "kittik_birthday")
    private Date birthDate;
    @Basic
    @Column(name = "kittik_breed")
    private Breed breed;

    @Basic
    @Column(name = "kittik_color")
    private Color color;
    @ManyToOne(fetch = FetchType.LAZY)
    private Owners owner;

    @OneToMany(mappedBy = "kitties", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Friendship> friendships = new HashSet<>();

    public Kitties() {}

    public Kitties(String name, Date birthDate, Breed breed, Color color) {
        this.name = name;
        this.birthDate = birthDate;
        this.breed = breed;
        this.color = color;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }
    public Breed getBreed() { return breed; }
    public void setBreed(Breed breed) { this.breed = breed; }
    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }
    public Owners getOwner() { return owner; }
    public void setOwner(Owners owner) { this.owner = owner; }
    public Set<Friendship> getFriendships() { return friendships; }

    // Helper methods
    public void addFriend(Kitties friend) {
        Friendship friendship = new Friendship(this, friend);
        friendships.add(friendship);
    }

    public void removeFriend(Kitties friend) {
        friendships.removeIf(f -> f.getFriend().equals(friend));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Kitties kitties = (Kitties) o;
        return id != null && id.equals(kitties.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}