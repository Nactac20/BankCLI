package Models;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "owners")
public class Owners {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Basic
    @Column(name = "owner_name")
    private String name;
    @Basic
    @Column(name="owner_birthDate")
    private LocalDate birthDate;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Kitties> kitties = new HashSet<>();


    public Owners(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public Owners() {
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public Set<Kitties> getKitties() { return kitties; }

    public void addKitty(Kitties kitty) {
        kitties.add(kitty);
        kitty.setOwner(this);
    }

    public void removeKitty(Kitties kitty) {
        kitties.remove(kitty);
        kitty.setOwner(null);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Owners owners = (Owners) o;
        return id != null && id.equals(owners.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}