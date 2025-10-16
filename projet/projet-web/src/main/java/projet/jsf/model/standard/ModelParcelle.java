package projet.jsf.model.standard;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import projet.commun.dto.DtoParcelle;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceParcelle;
import projet.jsf.data.Parcelle;
import projet.jsf.data.mapper.IMapperParcelle;
import projet.jsf.util.UtilJsf;

@SuppressWarnings("serial")
@Named
@ViewScoped
public class ModelParcelle implements Serializable {

    //-------
    // Champs
    //-------
    private List<Parcelle> liste;
    private Parcelle courant;

    @EJB
    private IServiceParcelle serviceParcelle;

    @Inject
    private IMapperParcelle mapper;

    //-------
    // Getters
    //-------
    public List<Parcelle> getListe() {
        if (liste == null) {
            liste = new ArrayList<>();
            for (DtoParcelle dto : serviceParcelle.listerTout()) {
                liste.add(mapper.map(dto));
            }
        }
        return liste;
    }

    public Parcelle getCourant() {
        if (courant == null) {
            courant = new Parcelle();
        }
        return courant;
    }

    public void setCourant(Parcelle courant) {
        this.courant = courant;
    }

    //-------
    // Initialisations
    //-------
    public String actualiserCourant() {
        if (courant != null) {
            DtoParcelle dto = serviceParcelle.retrouver(courant.getId());
            if (dto == null) {
                UtilJsf.messageError("La parcelle demandée n'existe pas.");
                return "liste";
            } else {
                courant = mapper.map(dto);
            }
        }
        return null;
    }

    //-------
    // Actions
    //-------
    public String validerMiseAJour() {
        try {
            if (courant.getId() == 0) { // nouvelle parcelle
                serviceParcelle.inserer(mapper.map(courant));
            } else {
                serviceParcelle.modifier(mapper.map(courant));
            }

            UtilJsf.messageInfo("Parcelle enregistrée avec succès.");
            return "listeParcelle"; // redirection vers la page liste des parcelles

        } catch (ExceptionValidation e) {
            UtilJsf.messageError(e);
            return null;
        }
    }

    public String supprimer(Parcelle item) {
        try {
            serviceParcelle.supprimer(item.getId());
            liste.remove(item);
            UtilJsf.messageInfo("Parcelle supprimée avec succès.");
        } catch (ExceptionValidation e) {
            UtilJsf.messageError(e);
        }
        return null;
    }
}
