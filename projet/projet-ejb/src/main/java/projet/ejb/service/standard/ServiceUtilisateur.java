package projet.ejb.service.standard;

import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.inject.Inject;

import projet.commun.dto.DtoUtilisateur;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceUtilisateur;
import projet.ejb.dao.IDaoUtilisateur;
import projet.ejb.data.Utilisateur;
import projet.ejb.data.mapper.IMapperEjb;

@Stateless
@Remote(IServiceUtilisateur.class)
public class ServiceUtilisateur implements IServiceUtilisateur {

    //-------
    // Champs
    //-------

    @Inject
    private IMapperEjb mapper;

    @Inject
    private IDaoUtilisateur daoUtilisateur;

    //-------
    // Actions CRUD
    //-------

    @Override
    public int inserer(DtoUtilisateur dtoUtilisateur) throws ExceptionValidation {
        verifierValiditeDonnees(dtoUtilisateur);
        Utilisateur utilisateur = mapper.map(dtoUtilisateur);
        return daoUtilisateur.inserer(utilisateur);
    }

    @Override
    public void modifier(DtoUtilisateur dtoUtilisateur) throws ExceptionValidation {
        verifierValiditeDonnees(dtoUtilisateur);
        daoUtilisateur.modifier(mapper.map(dtoUtilisateur));
    }

    @Override
    public void supprimer(int idUtilisateur) throws ExceptionValidation {
        daoUtilisateur.supprimer(idUtilisateur);
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public DtoUtilisateur retrouver(int idUtilisateur) {
        return mapper.map(daoUtilisateur.retrouver(idUtilisateur));
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public List<DtoUtilisateur> listerTout() {
        List<DtoUtilisateur> liste = new ArrayList<>();
        for (Utilisateur utilisateur : daoUtilisateur.listerTout()) {
            liste.add(mapper.map(utilisateur));
        }
        return liste;
    }

    //-------
    // Méthodes auxiliaires
    //-------

    /**
     * Vérifie la validité des données de l'utilisateur avant enregistrement.
     */
    private void verifierValiditeDonnees(DtoUtilisateur dtoUtilisateur) throws ExceptionValidation {

        StringBuilder message = new StringBuilder();

        // Vérification du pseudo
        if (dtoUtilisateur.getPseudo() == null || dtoUtilisateur.getPseudo().isEmpty()) {
            message.append("\nLe pseudo est absent.");
        } else if (dtoUtilisateur.getPseudo().length() < 3) {
            message.append("\nLe pseudo est trop court.");
        } else if (dtoUtilisateur.getPseudo().length() > 25) {
            message.append("\nLe pseudo est trop long.");
        } else if (!daoUtilisateur.verifierUnicitePseudo(dtoUtilisateur.getPseudo(), dtoUtilisateur.getId())) {
            message.append("\nLe pseudo " + dtoUtilisateur.getPseudo() + " est déjà utilisé.");
        }

        // Vérification du mot de passe
        if (dtoUtilisateur.getMotDePasse() == null || dtoUtilisateur.getMotDePasse().isEmpty()) {
            message.append("\nLe mot de passe est absent.");
        } else if (dtoUtilisateur.getMotDePasse().length() < 3) {
            message.append("\nLe mot de passe est trop court.");
        } else if (dtoUtilisateur.getMotDePasse().length() > 25) {
            message.append("\nLe mot de passe est trop long.");
        }

        // Vérification de l’e-mail
        if (dtoUtilisateur.getEmail() == null || dtoUtilisateur.getEmail().isEmpty()) {
            message.append("\nL'adresse e-mail est absente.");
        }

        // Si des erreurs ont été trouvées
        if (message.length() > 0) {
            throw new ExceptionValidation(message.toString().substring(1));
        }
    }
}
