package Entity;

import Interface.Empruntable;

public abstract class Document implements Empruntable {
    private String code;
    private String titre;
    private int annee;
    private boolean emprunte;

    private static int nbDocument;
    public static final int ANNEE_MIN = 1900;

    public Document(String code, String titre, int annee) {
        this.code = code;
        this.titre = titre;
        this.annee = annee;
    }

    public Document(String code, String titre) {
        this(code, titre, 2026);
    }
    public String getCode() {
        return code;
    }
    public String getTitre() {
        return titre;
    }
    public int getAnnee() {
        return annee;
    }
    public void setAnnee(int annee) {
        if (annee >= ANNEE_MIN && annee <= 2026) {
            this.annee = annee;
        }
        else {
            System.out.println("Annee invalide");
        }
    }
    public void Emprunter() {
        if (emprunte) {
            System.out.println("Deja emprunter");
        }
        else {
            this.emprunte = true;
        }
    }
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
        return "Entity.Document{" + "code=" + code + ", titre=" + titre + ", annee=" + annee + ", estDisponible=" +  estDisponible() + '}';
    }

}

