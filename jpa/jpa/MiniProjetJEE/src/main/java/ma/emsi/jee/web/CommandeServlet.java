package ma.emsi.jee.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import ma.emsi.jee.dao.ArticleDAO;
import ma.emsi.jee.dao.CommandeDAO;
import ma.emsi.jee.model.Article;
import ma.emsi.jee.model.Commande;
import ma.emsi.jee.model.LigneCommande;

@WebServlet("/commander")
public class CommandeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final CommandeDAO commandeDAO = new CommandeDAO();
    private final ArticleDAO articleDAO = new ArticleDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login");
            return;
        }

        try {
            int userId = (int) session.getAttribute("userId");
            List<LigneCommande> panier = getPanier(session);
            if (panier.isEmpty()) {
                response.sendRedirect("panier?msg=empty");
                return;
            }

            Commande cmd = new Commande(userId);
            for (LigneCommande lignePanier : panier) {
                if (lignePanier.getQuantite() <= 0) {
                    response.sendRedirect("panier?msg=error_data");
                    return;
                }

                Article article = articleDAO.getById(lignePanier.getIdArticle());
                if (article == null || article.getQuantite_stock() < lignePanier.getQuantite()) {
                    response.sendRedirect("panier?msg=stock_error");
                    return;
                }

                LigneCommande ligneCommande = new LigneCommande(
                    article.getId(),
                    lignePanier.getQuantite(),
                    article.getPrix()
                );
                ligneCommande.setNomArticle(article.getDescription());
                cmd.getLignes().add(ligneCommande);
            }

            boolean succes = commandeDAO.enregistrerCommande(cmd);
            if (!succes) {
                response.sendRedirect("panier?msg=stock_error");
                return;
            }

            session.removeAttribute("panier");
            response.sendRedirect("articles?msg=order_success");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("panier?msg=error");
        }
    }

    @SuppressWarnings("unchecked")
    private List<LigneCommande> getPanier(HttpSession session) {
        List<LigneCommande> panier = (List<LigneCommande>) session.getAttribute("panier");
        if (panier == null) {
            return new ArrayList<>();
        }
        return panier;
    }
}
