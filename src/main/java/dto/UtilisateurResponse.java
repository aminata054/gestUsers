package dto;

import beans.Utilisateur;

public class UtilisateurResponse {
    private boolean succes;
    private String message;
    private Utilisateur utilisateur;

    public UtilisateurResponse(boolean succes, String message, Utilisateur utilisateur) {
        this.succes = succes;
        this.message = message;
        this.utilisateur = utilisateur;
    }

    public boolean isSucces() { return succes; }
    public String getMessage() { return message; }
    public Utilisateur getUtilisateur() { return utilisateur; }
}