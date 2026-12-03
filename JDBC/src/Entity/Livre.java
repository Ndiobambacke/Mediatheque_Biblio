package Entity;

public class Livre extends Document {
    private String auteur;
    private int nbPages;

    public Livre(String code,String titre,int annee,String auteur, int nbPages) {
        super(code,titre,annee);
        this.auteur = auteur;
        this.nbPages = nbPages;
    }
    public String getAuteur() {
        return auteur;
    }
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }
    public int getNbPages() {
        return nbPages;
    }
    public void setNbPages(int nbPages) {
        this.nbPages = nbPages;
    }
    @Override
    public int calculerPrix() {
        return 200;
    }
    @Override
    public String toString() {
        return super.toString() + " | " + auteur + " , " + nbPages + " pages.";
    }

    @Override
    public void emprunter() {

    }
}