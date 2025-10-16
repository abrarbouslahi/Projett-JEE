package projet.ejb.dao.jpa;

import static javax.ejb.TransactionAttributeType.MANDATORY;
import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import projet.ejb.dao.IDaoParcelle;
import projet.ejb.data.Parcelle;

@Stateless
@Local
@TransactionAttribute(MANDATORY)
public class DaoParcelle implements IDaoParcelle {

    //-------
    // Champs
    //-------
    @PersistenceContext
    private EntityManager em;

    //-------
    // Actions CRUD
    //-------

    @Override
    public int inserer(Parcelle parcelle) {
        em.persist(parcelle);
        em.flush(); // pour récupérer l’ID généré
        return parcelle.getId();
    }

    @Override
    public void modifier(Parcelle parcelle) {
        em.merge(parcelle);
    }

    @Override
    public void supprimer(int idParcelle) {
        Parcelle p = retrouver(idParcelle);
        if (p != null) {
            em.remove(p);
        }
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public Parcelle retrouver(int idParcelle) {
        return em.find(Parcelle.class, idParcelle);
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public List<Parcelle> listerTout() {
        em.clear();
        var jpql = "SELECT p FROM Parcelle p ORDER BY p.numeroParcelle";
        var query = em.createQuery(jpql, Parcelle.class);
        return query.getResultList();
    }

    //-------
    // Vérifications spécifiques
    //-------

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public boolean verifierUniciteNumero(int numeroParcelle, int idParcelle) {
        var jpql = "SELECT COUNT(p) FROM Parcelle p WHERE p.numeroParcelle = :numero AND p.id <> :idParcelle";
        var query = em.createQuery(jpql, Long.class);
        query.setParameter("numero", numeroParcelle);
        query.setParameter("idParcelle", idParcelle);
        return query.getSingleResult() == 0;
    }
}
