package projet.commun.service;

import java.util.List;
import projet.commun.dto.DtoParcelle;
import projet.commun.exception.ExceptionValidation;

public interface IServiceParcelle {

    // Insérer une nouvelle parcelle
    int inserer(DtoParcelle dtoParcelle) throws ExceptionValidation;

    // Modifier une parcelle existante
    void modifier(DtoParcelle dtoParcelle) throws ExceptionValidation;

    // Supprimer une parcelle par son ID
    void supprimer(int idParcelle) throws ExceptionValidation;

    // Retrouver une parcelle par son ID
    DtoParcelle retrouver(int idParcelle);

    // Lister toutes les parcelles
    List<DtoParcelle> listerTout();
}
