package Entity;

import interfaces.Empruntable;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
@MappedSuperclass
public abstract class Document implements Empruntable {

    @Id
    @Column(name = "code", length = 20)
    private String code;

    @Column(name = "titre", nullable = false)
    private String titre;

    @Column(name = "annee")
    private int annee;

    @Column(name = "emprunte", nullable = false)
    private boolean emprunte;

    public static final int ANNEE_MIN = 1900;
    protected Document() {
    }
    protected Document(String code, String titre, int annee) {
        this.code = code;
        this.titre = titre;
        this.annee = annee;
    }
    public String getCode() { return code; }
    public String getTitre() { return titre; }
    public int getAnnee() { return annee; }

    public void setAnnee(int annee) {
        if (annee >= ANNEE_MIN && annee <= java.time.Year.now().getValue()) {
            this.annee = annee;
        } else {
            System.out.println("Annee invalide");
        }
    }
    @Override
    public void emprunter() {
        if (emprunte) {
            System.out.println("Deja emprunte");
        } else {
            this.emprunte = true;
        }
    }
    @Override
    public void rendre() {

        this.emprunte = false;
    }
    @Override
    public boolean estDisponible() {

        return !emprunte;
    }
    public abstract int calculerPrix();
    @Override
    public String toString() {
        return "Document{code=" + code + ", titre=" + titre + ", annee=" + annee
                + ", estDisponible=" + estDisponible() + "}";
    }
}
