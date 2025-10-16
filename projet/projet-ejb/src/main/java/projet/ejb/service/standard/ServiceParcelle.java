package projet.ejb.service.standard;

import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.inject.Inject;

import projet.commun.dto.DtoParcelle;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceParcelle;
import projet.ejb.dao.IDaoParcelle;
import projet.ejb.data.Parcelle;
import projet.ejb.data.mapper.IMapperEjb;

@Stateless
@Remote(IServiceParcelle.class)
public class ServiceParcelle implements IServiceParcelle {

    //-------
    // Champs
    //-------
    @Inject
    private IMapperEjb mapper;

    @Inject
    private IDaoParcelle daoParcelle;

    //-------
    // Actions CRUD
    //-------

    @Override
    public int inserer(DtoParcelle dtoParcelle) throws ExceptionValidation {
        verifierValiditeDonnees(dtoParcelle);
        Parcelle parcelle = mapper.map(dtoParcelle);
        return daoParcelle.inserer(parcelle);
    }

    @Override
    public void modifier(DtoParcelle dtoParcelle) throws ExceptionValidation {
        verifierValiditeDonnees(dtoParcelle);
        daoParcelle.modifier(mapper.map(dtoParcelle));
    }

    @Override
    public void supprimer(int idParcelle) throws ExceptionValidation {
        daoParcelle.supprimer(idParcelle);
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public DtoParcelle retrouver(int idParcelle) {
        return mapper.map(daoParcelle.retrouver(idParcelle));
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public List<DtoParcelle> listerTout() {
        List<DtoParcelle> liste = new ArrayList<>();
        for (Parcelle parcelle : daoParcelle.listerTout()) {
            liste.add(mapper.map(parcelle));
        }
        return liste;
    }

    //-------
    // Méthodes auxiliaires
    //-------

    /**
     * Vérifie la validité des données de la parcelle avant enregistrement.
     */
    private void verifierValiditeDonnees(DtoParcelle dtoParcelle) throws ExceptionValidation {
        StringBuilder message = new StringBuilder();

        // Vérification du numéro de parcelle
        if (dtoParcelle.getNumeroParcelle() <= 0) {
            message.append("\nLe numéro de la parcelle doit être supérieur à 0.");
        } else if (!daoParcelle.verifierUniciteNumero(dtoParcelle.getNumeroParcelle(), dtoParcelle.getId())) {
            message.append("\nLe numéro de parcelle " + dtoParcelle.getNumeroParcelle() + " est déjà utilisé.");
        }

        // Vérification de la surface
        if (dtoParcelle.getSurfaceM2() <= 0) {
            message.append("\nLa surface de la parcelle doit être supérieure à 0.");
        }

        // Si des erreurs ont été trouvées
        if (message.length() > 0) {
            throw new ExceptionValidation(message.toString().substring(1));
        }
    }
}
