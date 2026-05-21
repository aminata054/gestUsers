package servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import services.ServiceFactory;

@WebServlet("/users")
public class ListUsers extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String LIST_USER = "/WEB-INF/listerUtilisateur.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("utilisateurs", ServiceFactory.getUtilisateurService().getAll());
        getServletContext().getRequestDispatcher(LIST_USER).forward(req, resp);
    }
}