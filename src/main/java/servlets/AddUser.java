package servlets;

import java.io.IOException;

import beans.Utilisateur;
import dao.UtilisateurDao;
import dto.UtilisateurRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import services.ServiceFactory;
import services.UtilisateurException;

@WebServlet("/add")
public class AddUser extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String ADD_USER_FORM = "/WEB-INF/ajouterUtilisateur.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        getServletContext().getRequestDispatcher(ADD_USER_FORM).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        UtilisateurRequest request = new UtilisateurRequest();
        request.setNom(req.getParameter("nom"));
        request.setPrenom(req.getParameter("prenom"));
        request.setLogin(req.getParameter("login"));
        request.setPassword(req.getParameter("password"));

        try {
            ServiceFactory.getUtilisateurService().ajouter(request);
            resp.sendRedirect("users");
        } catch (UtilisateurException e) {
            req.setAttribute("erreur", e.getMessage());
            getServletContext().getRequestDispatcher(ADD_USER_FORM).forward(req, resp);
        }
    }
}