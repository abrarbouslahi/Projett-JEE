package projet.jsf.util;

import javax.enterprise.context.SessionScoped;
import javax.inject.Named;

import projet.jsf.data.Utilisateur;

@SuppressWarnings("serial")
@SessionScoped
@Named
public class UtilisateurActif extends Utilisateur {

    //-------
    // Méthodes
    //-------

    /** Vérifie si un utilisateur est connecté */
    public boolean isLoggedIn() {
        return getPseudo() != null;
    }

    /** Vérifie si l'utilisateur est administrateur (rôle = "admin") */
    public boolean isAdmin() {
        return isLoggedIn() && "admin".equalsIgnoreCase(getRole());
    }

    /** Déconnexion de l'utilisateur */
    public String disconnect() {
        UtilJsf.sessionInvalidate();
        UtilJsf.messageInfo("Vous avez été déconnecté.");
        return "connexion";
    }
}
