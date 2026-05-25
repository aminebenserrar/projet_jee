package ma.emsi.jee.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import ma.emsi.jee.dao.CommandeDAO;

@WebServlet("/historique")
public class HistoriqueServlet extends HttpServlet {
    private CommandeDAO dao = new CommandeDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Sécurité : vérifier si l'utilisateur est admin ou connecté
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        // On récupère les données
        request.setAttribute("commandes", dao.recupererToutesLesCommandes());
        
        // On affiche la page
        request.getRequestDispatcher("historique.jsp").forward(request, response);
    }
}