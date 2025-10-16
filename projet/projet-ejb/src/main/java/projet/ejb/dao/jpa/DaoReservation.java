package projet.ejb.dao.jpa;

import static javax.ejb.TransactionAttributeType.MANDATORY;
import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import projet.ejb.dao.IDaoReservation;
import projet.ejb.data.Reservation;

@Stateless
@Local
@TransactionAttribute(MANDATORY)
public class DaoReservation implements IDaoReservation {

    //-------
    // Champs
    //-------

    @PersistenceContext
    private EntityManager em;

    //-------
    // Actions
    //-------

    @Override
    public int inserer(Reservation reservation) {
        em.persist(reservation);
        em.flush();
        return reservation.getId();
    }

    @Override
    public void modifier(Reservation reservation) {
        em.merge(reservation);
    }

    @Override
    public void supprimer(int idReservation) {
        em.remove(retrouver(idReservation));
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public Reservation retrouver(int idReservation) {
        return em.find(Reservation.class, idReservation);
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public List<Reservation> listerTout() {
        em.clear();
        var jpql = "SELECT r FROM Reservation r ORDER BY r.dateReservation DESC";
        var query = em.createQuery(jpql, Reservation.class);
        return query.getResultList();
    }
}
