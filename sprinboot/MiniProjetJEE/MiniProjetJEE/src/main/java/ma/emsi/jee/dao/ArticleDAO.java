package ma.emsi.jee.dao;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import ma.emsi.jee.model.Article;

public class ArticleDAO {
    public List<Article> listerTous() {
        return JPAUtil.execute(em -> {
            @SuppressWarnings("unchecked")
            List<Object[]> rows = em.createNativeQuery(
                "SELECT id, description, prix, date_expiration, quantite_stock FROM Article ORDER BY id")
                .getResultList();
            return mapperArticles(rows);
        });
    }

    public List<Article> rechercher(String motCle) {
        return JPAUtil.execute(em -> {
            @SuppressWarnings("unchecked")
            List<Object[]> rows = em.createNativeQuery(
                "SELECT id, description, prix, date_expiration, quantite_stock " +
                "FROM Article WHERE LOWER(description) LIKE ? ORDER BY id")
                .setParameter(1, "%" + motCle.toLowerCase() + "%")
                .getResultList();
            return mapperArticles(rows);
        });
    }

    public void ajouter(Article a) {
        JPAUtil.executeInTransactionVoid(em -> {
            em.createNativeQuery(
                    "INSERT INTO Article (description, prix, quantite_stock, date_expiration) VALUES (?, ?, ?, ?)")
                .setParameter(1, a.getDescription())
                .setParameter(2, a.getPrix())
                .setParameter(3, a.getQuantite_stock())
                .setParameter(4, a.getDate_expiration())
                .executeUpdate();
        });
    }

    public void supprimer(int id) {
        JPAUtil.executeInTransactionVoid(em -> {
            em.createNativeQuery("DELETE FROM Article WHERE id = ?")
                .setParameter(1, id)
                .executeUpdate();
        });
    }

    public Article getById(int id) {
        return JPAUtil.execute(em -> {
            @SuppressWarnings("unchecked")
            List<Object[]> rows = em.createNativeQuery(
                "SELECT id, description, prix, date_expiration, quantite_stock FROM Article WHERE id = ?")
                .setParameter(1, id)
                .getResultList();
            return rows.isEmpty() ? null : mapperArticle(rows.get(0));
        });
    }

    public void modifier(Article a) {
        JPAUtil.executeInTransactionVoid(em -> {
            em.createNativeQuery(
                    "UPDATE Article SET description = ?, prix = ?, date_expiration = ?, quantite_stock = ? WHERE id = ?")
                .setParameter(1, a.getDescription())
                .setParameter(2, a.getPrix())
                .setParameter(3, a.getDate_expiration())
                .setParameter(4, a.getQuantite_stock())
                .setParameter(5, a.getId())
                .executeUpdate();
        });
    }

    private List<Article> mapperArticles(List<Object[]> rows) {
        List<Article> articles = new ArrayList<>();
        for (Object[] row : rows) {
            articles.add(mapperArticle(row));
        }
        return articles;
    }

    private Article mapperArticle(Object[] row) {
        return new Article(
            ((Number) row[0]).intValue(),
            (String) row[1],
            ((Number) row[2]).doubleValue(),
            (Date) row[3],
            ((Number) row[4]).intValue()
        );
    }
}
