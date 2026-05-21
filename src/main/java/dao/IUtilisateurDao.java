package dao;

import beans.Utilisateur;
import java.util.List;

public interface IUtilisateurDao {
    boolean ajouter(Utilisateur utilisateur);
    List<Utilisateur> getAll();
    boolean modifier(Utilisateur utilisateur);
    boolean supprimer(int id);
    Utilisateur get(int id);
}