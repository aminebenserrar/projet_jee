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
import ma.emsi.jee.model.Article;
import ma.emsi.jee.model.LigneCommande;

@WebServlet("/panier")
public class PanierServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String PANIER_SESSION_KEY = "panier";
    private final ArticleDAO articleDAO = new ArticleDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        List<LigneCommande> panier = getPanier(session);
        request.setAttribute("panierItems", panier);
        request.setAttribute("panierCount", calculerQuantiteTotale(panier));
        request.setAttribute("panierTotal", calculerMontantTotal(panier));
        request.getRequestDispatcher("panier.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");
        if (action == null || action.isEmpty()) {
            response.sendRedirect("panier");
            return;
        }

        switch (action) {
            case "add":
                ajouterAuPanier(request, response, session);
                break;
            case "update":
                mettreAJourPanier(request, response, session);
                break;
            case "remove":
                supprimerDuPanier(request, response, session);
                break;
            case "clear":
                session.removeAttribute(PANIER_SESSION_KEY);
                response.sendRedirect("panier?msg=cleared");
                break;
            default:
                response.sendRedirect("panier");
                break;
        }
    }

    private void ajouterAuPanier(HttpServletRequest request, HttpServletResponse response, HttpSession session)
            throws IOException {
        try {
            int idArticle = Integer.parseInt(request.getParameter("idArticle"));
            int quantite = Integer.parseInt(request.getParameter("quantite"));
            if (quantite <= 0) {
                response.sendRedirect("articles?msg=error_data");
                return;
            }

            Article article = articleDAO.getById(idArticle);
            if (article == null || article.getQuantite_stock() <= 0) {
                response.sendRedirect("articles?msg=stock_error");
                return;
            }

            List<LigneCommande> panier = getPanier(session);
            LigneCommande ligneExistante = trouverLigne(panier, idArticle);
            int quantiteDemandee = quantite + (ligneExistante != null ? ligneExistante.getQuantite() : 0);
            if (quantiteDemandee > article.getQuantite_stock()) {
                response.sendRedirect("articles?msg=stock_error");
                return;
            }

            if (ligneExistante == null) {
                LigneCommande ligne = new LigneCommande(idArticle, quantite, article.getPrix());
                ligne.setNomArticle(article.getDescription());
                panier.add(ligne);
            } else {
                ligneExistante.setQuantite(quantiteDemandee);
                ligneExistante.setPrixUnitaire(article.getPrix());
                ligneExistante.setNomArticle(article.getDescription());
            }

            response.sendRedirect("articles?msg=cart_added");
        } catch (NumberFormatException e) {
            response.sendRedirect("articles?msg=error_data");
        }
    }

    private void mettreAJourPanier(HttpServletRequest request, HttpServletResponse response, HttpSession session)
            throws IOException {
        try {
            int idArticle = Integer.parseInt(request.getParameter("idArticle"));
            int quantite = Integer.parseInt(request.getParameter("quantite"));
            List<LigneCommande> panier = getPanier(session);
            LigneCommande ligne = trouverLigne(panier, idArticle);

            if (ligne == null) {
                response.sendRedirect("panier?msg=empty");
                return;
            }

            if (quantite <= 0) {
                panier.remove(ligne);
                nettoyerPanierSiVide(session, panier);
                response.sendRedirect("panier?msg=removed");
                return;
            }

            Article article = articleDAO.getById(idArticle);
            if (article == null || quantite > article.getQuantite_stock()) {
                response.sendRedirect("panier?msg=stock_error");
                return;
            }

            ligne.setQuantite(quantite);
            ligne.setPrixUnitaire(article.getPrix());
            ligne.setNomArticle(article.getDescription());
            response.sendRedirect("panier?msg=updated");
        } catch (NumberFormatException e) {
            response.sendRedirect("panier?msg=error_data");
        }
    }

    private void supprimerDuPanier(HttpServletRequest request, HttpServletResponse response, HttpSession session)
            throws IOException {
        try {
            int idArticle = Integer.parseInt(request.getParameter("idArticle"));
            List<LigneCommande> panier = getPanier(session);
            LigneCommande ligne = trouverLigne(panier, idArticle);
            if (ligne != null) {
                panier.remove(ligne);
            }

            nettoyerPanierSiVide(session, panier);
            response.sendRedirect("panier?msg=removed");
        } catch (NumberFormatException e) {
            response.sendRedirect("panier?msg=error_data");
        }
    }

    @SuppressWarnings("unchecked")
    private List<LigneCommande> getPanier(HttpSession session) {
        List<LigneCommande> panier = (List<LigneCommande>) session.getAttribute(PANIER_SESSION_KEY);
        if (panier == null) {
            panier = new ArrayList<>();
            session.setAttribute(PANIER_SESSION_KEY, panier);
        }
        return panier;
    }

    private LigneCommande trouverLigne(List<LigneCommande> panier, int idArticle) {
        for (LigneCommande ligne : panier) {
            if (ligne.getIdArticle() == idArticle) {
                return ligne;
            }
        }
        return null;
    }

    private int calculerQuantiteTotale(List<LigneCommande> panier) {
        int total = 0;
        for (LigneCommande ligne : panier) {
            total += ligne.getQuantite();
        }
        return total;
    }

    private double calculerMontantTotal(List<LigneCommande> panier) {
        double total = 0;
        for (LigneCommande ligne : panier) {
            total += ligne.getPrixUnitaire() * ligne.getQuantite();
        }
        return total;
    }

    private void nettoyerPanierSiVide(HttpSession session, List<LigneCommande> panier) {
        if (panier.isEmpty()) {
            session.removeAttribute(PANIER_SESSION_KEY);
        }
    }
}
