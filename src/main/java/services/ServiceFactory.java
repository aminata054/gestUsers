package services;

public class ServiceFactory {
    public static IUtilisateurService getUtilisateurService() {
        return new UtilisateurServiceImpl();
    }
}