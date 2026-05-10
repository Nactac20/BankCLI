package fluffy_city.Models;

import lombok.Getter;

@Getter
public enum Color {
    GRAY,
    WHITE,
    BLACK,
    GINGER,
    BROWN,
    GOLD;

    @Override
    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}