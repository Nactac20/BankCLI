package Models;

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
    PERSIANE;
    @Override
    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}
