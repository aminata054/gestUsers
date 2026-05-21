package dao;

public class DaoFactory {

    private static final String MODE = "mysql";

    public static IUtilisateurDao getUtilisateurDao() {
        if ("mysql".equalsIgnoreCase(MODE)) {
            return new UtilisateurDaoMysqlImpl();
        } else {
            return new UtilisateurDaoMemoryImpl();
        }
    }
}