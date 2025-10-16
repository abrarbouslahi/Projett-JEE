package projet.ejb.dao;

import java.util.List;
import projet.ejb.data.Parcelle;

public interface IDaoParcelle {

    // Insérer une nouvelle parcelle
    int inserer(Parcelle parcelle);

    // Modifier une parcelle existante
    void modifier(Parcelle parcelle);

    // Supprimer une parcelle par son ID
    void supprimer(int idParcelle);

    // Retrouver une parcelle par son ID
    Parcelle retrouver(int idParcelle);

    // Lister toutes les parcelles
    List<Parcelle> listerTout();

    // Vérifier que le numéro de parcelle est unique (utile à l’insertion/modification)
    boolean verifierUniciteNumero(int numeroParcelle, int idParcelle);
}
