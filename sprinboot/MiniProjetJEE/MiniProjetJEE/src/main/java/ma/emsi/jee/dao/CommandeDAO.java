package ma.emsi.jee.dao;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import ma.emsi.jee.model.Commande;
import ma.emsi.jee.model.LigneCommande;

public class CommandeDAO {
    public List<Commande> recupererToutesLesCommandes() {
        return JPAUtil.execute(em -> {
            @SuppressWarnings("unchecked")
            List<Object[]> rows = em.createNativeQuery(
                "SELECT c.id, c.date_commande, u.login, a.description, l.quantite " +
                "FROM Commande c " +
                "JOIN Utilisateur u ON c.utilisateur_id = u.id " +
                "JOIN LigneCommande l ON c.id = l.commande_id " +
                "JOIN Article a ON l.article_id = a.id " +
                "ORDER BY c.date_commande DESC, c.id DESC")
                .getResultList();

            Map<Integer, Commande> commandesMap = new LinkedHashMap<>();
            for (Object[] row : rows) {
                Integer idCommande = ((Number) row[0]).intValue();
                Commande commande = commandesMap.get(idCommande);
                if (commande == null) {
                    commande = new Commande();
                    commande.setId(idCommande);
                    commande.setDateCommande((Date) row[1]);
                    commande.setClient((String) row[2]);
                    commandesMap.put(idCommande, commande);
                }

                LigneCommande ligne = new LigneCommande();
                ligne.setNomArticle((String) row[3]);
                ligne.setQuantite(((Number) row[4]).intValue());
                commande.getLignes().add(ligne);
            }

            return new ArrayList<>(commandesMap.values());
        });
    }

    public boolean enregistrerCommande(Commande cmd) {
        if (cmd == null || cmd.getLignes() == null || cmd.getLignes().isEmpty()) {
            return false;
        }

        try {
            return JPAUtil.executeInTransaction(em -> {
                int commandeId = insererCommande(em, cmd.getUtilisateurId());
                for (LigneCommande ligne : cmd.getLignes()) {
                    if (!ajouterLigneCommande(em, commandeId, ligne)) {
                        return false;
                    }
                }
                return true;
            });
        } catch (RuntimeException e) {
            e.printStackTrace();
            return false;
        }
    }

    private int insererCommande(jakarta.persistence.EntityManager em, int utilisateurId) {
        em.createNativeQuery("INSERT INTO Commande (date_commande, utilisateur_id) VALUES (?, ?)")
            .setParameter(1, new Timestamp(System.currentTimeMillis()))
            .setParameter(2, utilisateurId)
            .executeUpdate();

        Number commandeId = (Number) em.createNativeQuery("SELECT CAST(SCOPE_IDENTITY() AS INT)")
            .getSingleResult();
        return commandeId.intValue();
    }

    private boolean ajouterLigneCommande(jakarta.persistence.EntityManager em, int commandeId, LigneCommande ligne) {
        Object[] article = lireArticle(em, ligne.getIdArticle());
        if (article == null) {
            return false;
        }

        int stock = ((Number) article[2]).intValue();
        if (stock < ligne.getQuantite()) {
            return false;
        }

        int updated = em.createNativeQuery(
                "UPDATE Article SET quantite_stock = quantite_stock - ? WHERE id = ? AND quantite_stock >= ?")
            .setParameter(1, ligne.getQuantite())
            .setParameter(2, ligne.getIdArticle())
            .setParameter(3, ligne.getQuantite())
            .executeUpdate();

        if (updated == 0) {
            return false;
        }

        em.createNativeQuery(
                "INSERT INTO LigneCommande (commande_id, article_id, quantite) VALUES (?, ?, ?)")
            .setParameter(1, commandeId)
            .setParameter(2, ligne.getIdArticle())
            .setParameter(3, ligne.getQuantite())
            .executeUpdate();
        return true;
    }

    private Object[] lireArticle(jakarta.persistence.EntityManager em, int articleId) {
        @SuppressWarnings("unchecked")
        List<Object[]> rows = em.createNativeQuery(
                "SELECT description, prix, quantite_stock FROM Article WHERE id = ?")
            .setParameter(1, articleId)
            .getResultList();
        return rows.isEmpty() ? null : rows.get(0);
    }
}
