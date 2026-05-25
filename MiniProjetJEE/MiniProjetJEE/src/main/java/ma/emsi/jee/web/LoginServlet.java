package ma.emsi.jee.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import ma.emsi.jee.dao.UtilisateurDAO;
import ma.emsi.jee.model.Utilisateur;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UtilisateurDAO dao = new UtilisateurDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Affiche la page de login
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String log = request.getParameter("login");
        String pass = request.getParameter("password");

        // On appelle le DAO (qui compare maintenant en clair)
        Utilisateur user = dao.valider(log, pass);

        if (user != null) {
            // AUTHENTIFICATION RÉUSSIE
            HttpSession session = request.getSession();
            
            // On stocke les infos importantes en session
            session.setAttribute("userId", user.getId());
            session.setAttribute("user", user.getLogin());
            session.setAttribute("role", user.getRole()); // ADMIN ou CLIENT

            // Redirection vers la liste des articles
            response.sendRedirect("articles");
        } else {
            // ÉCHEC : On renvoie vers le login avec un message d'erreur
            request.setAttribute("erreur", "Login ou mot de passe incorrect !");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}