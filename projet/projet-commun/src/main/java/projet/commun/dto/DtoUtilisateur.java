package projet.commun.dto;

import java.io.Serializable;


@SuppressWarnings("serial")
public class DtoUtilisateur implements Serializable  {

    //-------
    // Champs
    //-------
    
    private int id;
    private String pseudo;
    private String motDePasse;
    private String email;
    private String role;  // au lieu de flagAdmin

    //-------
    // Getters & Setters
    //-------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    
    
}