package services;

import beans.Utilisateur;
import dto.UtilisateurRequest;
import dto.UtilisateurResponse;
import java.util.List;

public interface IUtilisateurService {
    UtilisateurResponse ajouter(UtilisateurRequest request) throws UtilisateurException;
    List<Utilisateur> getAll();
    UtilisateurResponse modifier(UtilisateurRequest request) throws UtilisateurException;
    boolean supprimer(int id);
    Utilisateur get(int id);
}