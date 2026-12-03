package interfaces;

public interface Empruntable {
    void emprunter();
    void rendre();
    default boolean estDisponible() {
        return true;
    }
}
