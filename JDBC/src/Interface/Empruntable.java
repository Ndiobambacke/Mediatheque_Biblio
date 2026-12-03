package Interface;

public interface Empruntable {
    void emprunter();
    void rendre();
    default boolean estDisponible() {
        return true;
    }
}
