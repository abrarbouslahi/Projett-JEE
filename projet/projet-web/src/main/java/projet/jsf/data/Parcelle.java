package projet.jsf.data;

import java.io.Serializable;

@SuppressWarnings("serial")
public class Parcelle implements Serializable {

    private int id;
    private int numeroParcelle;
    private double surfaceM2;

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
    // Méthode utilitaire (facultative)
    //-------
    @Override
    public String toString() {
        return "Parcelle [id=" + id + ", numeroParcelle=" + numeroParcelle + ", surfaceM2=" + surfaceM2 + "]";
    }
}
