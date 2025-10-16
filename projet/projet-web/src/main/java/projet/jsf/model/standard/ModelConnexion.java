package projet.jsf.model.standard;

import javax.ejb.EJB;
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import projet.commun.dto.DtoUtilisateur;
import projet.commun.service.IServiceConnexion;
import projet.jsf.data.Utilisateur;
import projet.jsf.data.mapper.IMapper;
import projet.jsf.util.UtilisateurActif;
import projet.jsf.util.UtilJsf;

@RequestScoped
@Named
public class ModelConnexion {

    //-------
    // Champs
    //-------

    private Utilisateur courant;

    @Inject
    private UtilisateurActif utilisateurActif;

    @Inject
    private ModelInfo modelInfo;

    @EJB
    private IServiceConnexion serviceConnexion;

    @Inject
    private IMapper mapper;

    //-------
    // Getters 
    //-------

    public Utilisateur getCourant() {
        if (courant == null) {
            courant = new Utilisateur();
        }
        return courant;
    }

    public void setCourant(Utilisateur courant) {
        this.courant = courant;
    }

    //-------
    // Actions
    //-------

    public String connect() {
        DtoUtilisateur dto = serviceConnexion.sessionUtilisateurOuvrir(
                courant.getPseudo(), courant.getMotDePasse());

        if (dto != null) {
            mapper.update(utilisateurActif, mapper.map(dto));

            if ("admin".equalsIgnoreCase(dto.getRole())) {
                return "AccueilAdmin";   // redirige vers la page admin
            } else if ("user".equalsIgnoreCase(dto.getRole())) {
                return "listeParcelle-User";    // redirige vers la page utilisateur
            } else {
                UtilJsf.messageError("Rôle inconnu pour cet utilisateur.");
                return null;
            }

        } else {
            UtilJsf.messageError("Pseudo ou mot de passe invalide.");
            return null; // reste sur la même page
        }
    }


}
