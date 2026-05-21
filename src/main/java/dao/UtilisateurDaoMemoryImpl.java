package dao;

import beans.Utilisateur;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDaoMemoryImpl implements IUtilisateurDao {

    private static int currentId = 1;
    private static final List<Utilisateur> utilisateurs = new ArrayList<>();

    static {
        utilisateurs.add(new Utilisateur("Fall", "Aissa", "aissa", "passer"));
    }

    @Override
    public boolean ajouter(Utilisateur utilisateur) {
        utilisateur.setId(currentId++);
        utilisateurs.add(utilisateur);
        return true;
    }

    @Override
    public List<Utilisateur> getAll() {
        return utilisateurs;
    }

    @Override
    public boolean modifier(Utilisateur user) {
        for (Utilisateur u : utilisateurs) {
            if (u.getId() == user.getId()) {
                u.setNom(user.getNom());
                u.setPrenom(user.getPrenom());
                u.setLogin(user.getLogin());
                u.setPassword(user.getPassword());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean supprimer(int id) {
        return utilisateurs.removeIf(u -> u.getId() == id);
    }

    @Override
    public Utilisateur get(int id) {
        for (Utilisateur u : utilisateurs) {
            if (u.getId() == id) return u;
        }
        return null;
    }
}