package ma.emsi.jee.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import ma.emsi.jee.dao.ArticleDAO;
import ma.emsi.jee.model.Article;
import ma.emsi.jee.model.LigneCommande;

@WebServlet("/articles")
public class ArticleServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final ArticleDAO dao = new ArticleDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");
        String idParam = request.getParameter("id");
        String keyword = request.getParameter("keyword");

        if ("delete".equals(action) && idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                dao.supprimer(id);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
            response.sendRedirect("articles");
            return;
        }

        if ("edit".equals(action) && idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                Article articleAModifier = dao.getById(id);
                request.setAttribute("art", articleAModifier);
                request.getRequestDispatcher("modifierArticle.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                e.printStackTrace();
                response.sendRedirect("articles");
            }
            return;
        }

        List<Article> liste;
        if (keyword != null && !keyword.isEmpty()) {
            liste = dao.rechercher(keyword);
        } else {
            liste = dao.listerTous();
        }

        request.setAttribute("listeArticles", liste);
        request.setAttribute("panierCount", compterArticlesPanier(session));
        request.getRequestDispatcher("articles.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        try {
            String idStr = request.getParameter("id");
            String desc = request.getParameter("description");
            double prix = Double.parseDouble(request.getParameter("prix"));
            int stock = Integer.parseInt(request.getParameter("stock"));
            String dateStr = request.getParameter("expiration");

            if (prix <= 0 || stock < 0) {
                response.sendRedirect("articles?msg=error_data");
                return;
            }

            java.sql.Date dateExp = (dateStr == null || dateStr.isEmpty()) ? null : java.sql.Date.valueOf(dateStr);

            if (idStr == null || idStr.isEmpty()) {
                dao.ajouter(new Article(0, desc, prix, dateExp, stock));
            } else {
                int id = Integer.parseInt(idStr);
                dao.modifier(new Article(id, desc, prix, dateExp, stock));
            }

            response.sendRedirect("articles?msg=success");
        } catch (NumberFormatException e) {
            response.sendRedirect("articles?msg=error_data");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("articles?msg=error");
        }
    }

    @SuppressWarnings("unchecked")
    private int compterArticlesPanier(HttpSession session) {
        List<LigneCommande> panier = (List<LigneCommande>) session.getAttribute("panier");
        if (panier == null) {
            return 0;
        }

        int total = 0;
        for (LigneCommande ligne : panier) {
            total += ligne.getQuantite();
        }
        return total;
    }
}
