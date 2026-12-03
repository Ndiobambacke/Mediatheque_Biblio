package Entity;

public class Dvd extends Document {
    private String realisateur;
    private int duree;

    public Dvd(String code,String titre,int annee,String realisateur, int duree) {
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
        if (duree > 120) {
            return 600;
        }
        else {
            return 500;
        }
    }
    @Override
    public String toString(){
        return super.toString() + " | " + realisateur + " , " + duree + " min.";
    }
    public int calculerPrix(int nbJours){
        return calculerPrix()*nbJours;
    }

    @Override
    public void emprunter() {

    }
}
