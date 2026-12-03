package Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "dvd")
public class Dvd extends Document {
    @Column(name = "realisateur")
    private String realisateur;


    @Column(name = "duree")
    private int duree;

    protected Dvd() {
    }

    public Dvd(String code, String titre, int annee, String realisateur, int duree) {
        super(code, titre, annee);
        this.realisateur = realisateur;
        this.duree = duree;
    }

    public String getRealisateur() {
        return realisateur;
    }
    public void setRealisateur(String realisateur) {
        this.realisateur = realisateur;
    }
    public int getDuree() {

        return duree;
    }
    public void setDuree(int duree) {

        this.duree = duree;
    }
    @Override
    public int calculerPrix() {

        return duree > 120 ? 600 : 500;
    }
    public int calculerPrix(int nbJours) {

        return calculerPrix() * nbJours;
    }
    @Override
    public String toString() {

        return super.toString() + " | " + realisateur + " , " + duree + " min.";
    }
}
