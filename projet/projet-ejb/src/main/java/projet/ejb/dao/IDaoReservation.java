package projet.ejb.dao;

import java.util.List;

import projet.ejb.data.Reservation;

public interface IDaoReservation {

    // Insérer une nouvelle réservation
    int inserer(Reservation reservation);

    // Modifier une réservation existante
    void modifier(Reservation reservation);

    // Supprimer une réservation par son identifiant
    void supprimer(int idReservation);

    // Retrouver une réservation par son identifiant
    Reservation retrouver(int idReservation);

    // Lister toutes les réservations
    List<Reservation> listerTout();
}
