package projet.jsf.model.standard;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import projet.commun.dto.DtoReservation;
import projet.commun.exception.ExceptionValidation;
import projet.commun.service.IServiceParcelle;
import projet.commun.service.IServiceReservation;
import projet.commun.service.IServiceUtilisateur;
import projet.jsf.data.Reservation;
import projet.jsf.data.mapper.IMapperReservation;
import projet.jsf.util.UtilJsf;
import javax.annotation.PostConstruct;
import javax.faces.context.FacesContext;

@SuppressWarnings("serial")
@Named
@ViewScoped
public class ModelReservation implements Serializable {

    //-------
    // Champs
    //-------

    private List<Reservation> liste;
    private Reservation courant;

    @EJB
    private IServiceReservation serviceReservation;

    @EJB
    private IServiceUtilisateur serviceUtilisateur;

    @EJB
    private IServiceParcelle serviceParcelle;


    @Inject
    private IMapperReservation mapper;

    //-------
    // Getters / Setters
    //-------
    @PostConstruct
    public void init() {
        if (courant == null) {
            courant = new Reservation();

            try {
                var params = FacesContext.getCurrentInstance()
                        .getExternalContext()
                        .getRequestParameterMap();

                String idUserParam = params.get("userId");
                String idParcelleParam = params.get("parcelleId");

                if (idUserParam != null && !idUserParam.isEmpty()) {
                    courant.setUtilisateurId(Integer.parseInt(idUserParam));
                    System.out.println(" userId récupéré : " + idUserParam);
                }
                if (idParcelleParam != null && !idParcelleParam.isEmpty()) {
                    courant.setParcelleId(Integer.parseInt(idParcelleParam));
                    System.out.println(" parcelleId récupéré : " + idParcelleParam);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
            
        }
    }
    
    
    public List<Reservation> getListe() {
        if (liste == null) {
            liste = new ArrayList<>();
            for (DtoReservation dto : serviceReservation.listerTout()) {
                liste.add(mapper.map(dto));
            }
        }
        return liste;
    }

    public Reservation getCourant() {
        if (courant == null) {
            courant = new Reservation();
        }
        return courant;
    }

    public void setCourant(Reservation courant) {
        this.courant = courant;
    }

    //-------
    // Initialisations
    //-------

    public String actualiserCourant() {
        if (courant != null) {
            DtoReservation dto = serviceReservation.retrouver(courant.getId());
            if (dto == null) {
                UtilJsf.messageError("La réservation demandée n'existe pas.");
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
        	System.out.println("aaaaaaaaaaaaaaaaaa="+courant.getParcelleId()+" et b="+courant.getUtilisateurId());

            if (courant.getId() == 0) {
                serviceReservation.inserer(mapper.map(courant));
                UtilJsf.messageInfo(" Réservation enregistrée avec succès !");
            } else {
                serviceReservation.modifier(mapper.map(courant));
                UtilJsf.messageInfo(" Réservation mise à jour avec succès !");
            }
            return "listeParcelle-User?faces-redirect=true";
        } catch (ExceptionValidation e) {
            UtilJsf.messageError(e);
            return null;
        }
    }

    public String supprimer(Reservation item) {
        try {
            serviceReservation.supprimer(item.getId());
            getListe().remove(item);
            UtilJsf.messageInfo("Réservation supprimée avec succès.");
        } catch (ExceptionValidation e) {
            UtilJsf.messageError(e);
        }
        return null;
    }
    public String redirigerVersFormulaire(int idUtilisateur, int idParcelle) {
        System.out.println("🟢 Redirection avec userId=" + idUtilisateur + " / parcelleId=" + idParcelle);
        return "formulaireReservation.xhtml?faces-redirect=true&userId=" + idUtilisateur + "&parcelleId=" + idParcelle;
    }


    
    //bsh nbdellllllll id l essem 
    public String getPseudoUtilisateur(int idUtilisateur) {
        var dto = serviceUtilisateur.retrouver(idUtilisateur);
        return (dto != null) ? dto.getPseudo() : "Inconnu";
    }

    // --- Méthode pour récupérer le numéro de parcelle ---
    public String getNumeroParcelle(int idParcelle) {
        var dto = serviceParcelle.retrouver(idParcelle);
        return (dto != null) ? String.valueOf(dto.getNumeroParcelle()) : "Inconnue";
    }
 



}
