package projet.ejb.service.standard;

import static javax.ejb.TransactionAttributeType.NOT_SUPPORTED;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.inject.Inject;

import projet.commun.dto.DtoUtilisateur;
import projet.commun.service.IServiceConnexion;

import projet.ejb.dao.IDaoUtilisateur;
import projet.ejb.data.mapper.IMapperEjb;

@Stateless
@Remote
public class ServiceConnexion implements IServiceConnexion {

	//-------
	// Champs
	//-------

	@Inject
	private IMapperEjb mapper;
	@Inject
    private IDaoUtilisateur daoUtilisateur;

	//-------
	// Actions
	//-------

	@Override
	@TransactionAttribute(NOT_SUPPORTED)
    public DtoUtilisateur sessionUtilisateurOuvrir(String pseudo, String motDePasse) {
        // On vérifie dans la base si le pseudo et le mot de passe existent
        var utilisateur = daoUtilisateur.validerAuthentification(pseudo, motDePasse);

        // Si trouvé, on le convertit en DTO pour la couche supérieure (JSF)
        return mapper.map(utilisateur);
    }

    @Override
    @TransactionAttribute(NOT_SUPPORTED)
    public void sessionUtilisateurFermer() {
        // Ici, rien à faire car la gestion de session est souvent côté web (JSF)
    }

}
