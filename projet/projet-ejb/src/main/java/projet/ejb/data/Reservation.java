package projet.ejb.data;

import static javax.persistence.GenerationType.IDENTITY;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "reservation")
public class Reservation {

    //-------
    // Champs
    //-------

    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "id")
    private int id;

    // 🔹 Relation vers l’utilisateur
    @ManyToOne(optional = false)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    @ManyToOne(optional = false)
    @JoinColumn(name = "parcelle_id", nullable = false)
    private Parcelle parcelle;

    @Column(name = "culture_nom", nullable = false, length = 100)
    private String cultureNom;

    @Column(name = "telephone", length = 20)
    private String telephone;

    @Column(name = "date_reservation", nullable = false)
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

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Parcelle getParcelle() {
        return parcelle;
    }

    public void setParcelle(Parcelle parcelle) {
        this.parcelle = parcelle;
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
    // equals() et hashCode()
    //-------

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Reservation other = (Reservation) obj;
        return id == other.id;
    }

    //-------
    // toString() (optionnel)
    //-------

    @Override
    public String toString() {
        return "Reservation [id=" + id + ", cultureNom=" + cultureNom +
               ", telephone=" + telephone + ", dateReservation=" + dateReservation + "]";
    }
}
