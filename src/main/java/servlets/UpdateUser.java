package servlets;

import java.io.IOException;
import beans.Utilisateur;
import dto.UtilisateurRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import services.ServiceFactory;
import services.UtilisateurException;

@WebServlet("/update")
public class UpdateUser extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String UPDATE_USER_FORM = "/WEB-INF/modifierUtilisateur.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String id = req.getParameter("id");
        if (id != null && id.matches("[0-9]+")) {
            Utilisateur utilisateur = ServiceFactory.getUtilisateurService()
                                                    .get(Integer.parseInt(id));
            if (utilisateur != null) {
                req.setAttribute("utilisateur", utilisateur);
                getServletContext().getRequestDispatcher(UPDATE_USER_FORM).forward(req, resp);
                return;
            }
        }
        resp.sendRedirect("users");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || !idParam.matches("[0-9]+")) {
            resp.sendRedirect("users");
            return;
        }

        UtilisateurRequest request = new UtilisateurRequest();
        request.setId(Integer.parseInt(idParam));
        request.setNom(req.getParameter("nom"));
        request.setPrenom(req.getParameter("prenom"));
        request.setLogin(req.getParameter("login"));
        request.setPassword(req.getParameter("password"));

        try {
            ServiceFactory.getUtilisateurService().modifier(request);
        } catch (UtilisateurException e) {
            req.setAttribute("erreur", e.getMessage());
            req.setAttribute("utilisateur", ServiceFactory.getUtilisateurService()
                                                          .get(Integer.parseInt(idParam)));
            getServletContext().getRequestDispatcher(UPDATE_USER_FORM).forward(req, resp);
            return;
        }
        resp.sendRedirect("users");
    }
}