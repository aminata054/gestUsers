package services;

import beans.Utilisateur;
import dao.DaoFactory;
import dao.IUtilisateurDao;
import dto.UtilisateurRequest;
import dto.UtilisateurResponse;
import java.util.List;

public class UtilisateurServiceImpl implements IUtilisateurService {

    private final IUtilisateurDao dao = DaoFactory.getUtilisateurDao();

    @Override
    public UtilisateurResponse ajouter(UtilisateurRequest request) throws UtilisateurException {
        valider(request);
        Utilisateur u = new Utilisateur(
            request.getNom(), request.getPrenom(),
            request.getLogin(), request.getPassword()
        );
        dao.ajouter(u);
        return new UtilisateurResponse(true, "Utilisateur ajouté avec succès.", u);
    }

    @Override
    public List<Utilisateur> getAll() {
        return dao.getAll();
    }

    @Override
    public UtilisateurResponse modifier(UtilisateurRequest request) throws UtilisateurException {
        valider(request);
        Utilisateur u = new Utilisateur(
            request.getNom(), request.getPrenom(),
            request.getLogin(), request.getPassword()
        );
        u.setId(request.getId());
        boolean ok = dao.modifier(u);
        if (!ok) throw new UtilisateurException("Utilisateur introuvable.");
        return new UtilisateurResponse(true, "Utilisateur modifié.", u);
    }

    @Override
    public boolean supprimer(int id) {
        return dao.supprimer(id);
    }

    @Override
    public Utilisateur get(int id) {
        return dao.get(id);
    }

    private void valider(UtilisateurRequest r) throws UtilisateurException {
        if (r.getNom() == null || r.getNom().isBlank())
            throw new UtilisateurException("Le nom est obligatoire.");
        if (r.getPrenom() == null || r.getPrenom().isBlank())
            throw new UtilisateurException("Le prénom est obligatoire.");
        if (r.getLogin() == null || r.getLogin().isBlank())
            throw new UtilisateurException("Le login est obligatoire.");
        if (r.getPassword() == null || r.getPassword().isBlank())
            throw new UtilisateurException("Le mot de passe est obligatoire.");
    }
}