package projet.commun.dto;

import java.io.Serializable;

@SuppressWarnings("serial")
public class DtoParcelle implements Serializable {

    //-------
    // Champs
    //-------
    private int id;
    private int numeroParcelle;
    private double surfaceM2;

    //-------
    // Constructeurs
    //-------
    public DtoParcelle() {
    }

    public DtoParcelle(int id, int numeroParcelle, double surfaceM2) {
        this.id = id;
        this.numeroParcelle = numeroParcelle;
        this.surfaceM2 = surfaceM2;
    }

    //-------
    // Getters & Setters
    //-------
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumeroParcelle() {
        return numeroParcelle;
    }

    public void setNumeroParcelle(int numeroParcelle) {
        this.numeroParcelle = numeroParcelle;
    }

    public double getSurfaceM2() {
        return surfaceM2;
    }

    public void setSurfaceM2(double surfaceM2) {
        this.surfaceM2 = surfaceM2;
    }

    //-------
    // Méthode utilitaire (optionnelle)
    //-------
    @Override
    public String toString() {
        return String.format("Parcelle #%d - %.2f m²", numeroParcelle, surfaceM2);
    }
}
