package fluffy_city.Models;

import lombok.Getter;

@Getter
public enum Breed {
    CHARTREUX,
    BURMESE,
    BENGAL,
    ABYSSINIAN,
    BOBTAIL,
    KORAT,
    MANX,
    PETERBALD,
    BLUE,
    FOLD,
    SIAMESE,
    MAINECOON,
    PERSIAN;
    @Override
    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}