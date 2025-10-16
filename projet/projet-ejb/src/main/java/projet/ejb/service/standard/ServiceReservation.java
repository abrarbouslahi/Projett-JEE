package projet.ejb.service.standard;

import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.inject.Inject;

import projet.commun.dto.DtoReservation;
import projet.commun.dto.DtoUtilisateur;
import projet.commun.dto.DtoParcelle;


import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceReservation;
import projet.ejb.dao.IDaoParcelle;
import projet.ejb.dao.IDaoReservation;
import projet.ejb.dao.IDaoUtilisateur;
import projet.ejb.dao.jpa.DaoParcelle;
import projet.ejb.dao.jpa.DaoUtilisateur;
import projet.ejb.data.Reservation;
import projet.ejb.data.mapper.IMapperEjb;

@Stateless
@Remote(IServiceReservation.class)
public class ServiceReservation implements IServiceReservation {

    //-------
    // Champs
    //-------

    @Inject
    private IMapperEjb mapper;

    @Inject
    private IDaoReservation daoReservation;
    
    @Inject
    private IDaoUtilisateur daoUtilisateur;
    
    @Inject
    private IDaoParcelle daoParcelle;
    //-------
    // Actions CRUD
    //-------

    @Override
    public int inserer(DtoReservation dtoReservation) throws ExceptionValidation {
        verifierValiditeDonnees(dtoReservation);
        Reservation reservation = mapper.map(dtoReservation);
        reservation.setUtilisateur(daoUtilisateur.retrouver(dtoReservation.getUtilisateurId()));
        reservation.setParcelle(daoParcelle.retrouver(dtoReservation.getParcelleId()));  
        return daoReservation.inserer(reservation);
    }
    

    @Override
    public void modifier(DtoReservation dtoReservation) throws ExceptionValidation {
        verifierValiditeDonnees(dtoReservation);
        daoReservation.modifier(mapper.map(dtoReservation));
    }

    @Override
    public void supprimer(int idReservation) throws ExceptionValidation {
        daoReservation.supprimer(idReservation);
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public DtoReservation retrouver(int idReservation) {
        return mapper.map(daoReservation.retrouver(idReservation));
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public List<DtoReservation> listerTout() {
        List<DtoReservation> liste = new ArrayList<>();
        for (Reservation reservation : daoReservation.listerTout()) {
            liste.add(mapper.map(reservation));
        }
        return liste;
    }

    //-------
    // Méthodes auxiliaires
    //-------

    
    
    /**
     * Vérifie la validité des données d'une réservation avant enregistrement.
     */
    private void verifierValiditeDonnees(DtoReservation dtoReservation) throws ExceptionValidation {

        StringBuilder message = new StringBuilder();

        // Vérifie que l'utilisateur est présent
        if (dtoReservation.getUtilisateurId() <= 0) {
            message.append("\nL'identifiant de l'utilisateur est manquant ou invalide.");
        }

        // Vérifie que la parcelle est présente
        if (dtoReservation.getParcelleId() <= 0) {
            message.append("\nL'identifiant de la parcelle est manquant ou invalide.");
        }

        // Vérifie la culture
        if (dtoReservation.getCultureNom() == null || dtoReservation.getCultureNom().trim().isEmpty()) {
            message.append("\nLe nom de la culture est obligatoire.");
        }

        // Vérifie le téléphone
        if (dtoReservation.getTelephone() != null && dtoReservation.getTelephone().length() > 20) {
            message.append("\nLe numéro de téléphone est trop long (max 20 caractères).");
        }

        // Si des erreurs ont été trouvées
        if (message.length() > 0) {
            throw new ExceptionValidation(message.toString().substring(1));
        }
    }
}
