package projet.commun.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

@SuppressWarnings("serial")
public class DtoReservation implements Serializable {

    //-------
    // Champs
    //-------

    private int id;
    private int utilisateurId;
    private int parcelleId;
    private String cultureNom;
    private String telephone;
    private LocalDateTime dateReservation;

    //-------
    // Getters & Setters
    //-------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public int getParcelleId() {
        return parcelleId;
    }

    public void setParcelleId(int parcelleId) {
        this.parcelleId = parcelleId;
    }

    public String getCultureNom() {
        return cultureNom;
    }

    public void setCultureNom(String cultureNom) {
        this.cultureNom = cultureNom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public LocalDateTime getDateReservation() {
        return dateReservation;
    }

    public void setDateReservation(LocalDateTime dateReservation) {
        this.dateReservation = dateReservation;
    }

    //-------
    // toString (optionnel, utile pour debug)
    //-------
    @Override
    public String toString() {
        return "DtoReservation{" +
                "id=" + id +
                ", utilisateurId=" + utilisateurId +
                ", parcelleId=" + parcelleId +
                ", cultureNom='" + cultureNom + '\'' +
                ", telephone='" + telephone + '\'' +
                ", dateReservation=" + dateReservation +
                '}';
    }
}
