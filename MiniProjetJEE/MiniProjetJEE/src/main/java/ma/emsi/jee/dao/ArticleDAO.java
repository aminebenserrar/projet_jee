package ma.emsi.jee.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import ma.emsi.jee.model.Article;

public class ArticleDAO {
    
    public List<Article> listerTous() {
        List<Article> articles = new ArrayList<>();
        String sql = "SELECT id, description, prix, date_expiration, quantite_stock FROM Article";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                articles.add(new Article(
                    rs.getInt("id"),
                    rs.getString("description"),
                    rs.getDouble("prix"),
                    rs.getDate("date_expiration"),
                    rs.getInt("quantite_stock")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return articles;
    }
    public List<Article> rechercher(String motCle) {
        List<Article> articles = new ArrayList<>();
        // On cherche les articles dont la description contient le mot-clé
        String sql = "SELECT * FROM Article WHERE description LIKE ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, "%" + motCle + "%"); // Le % permet de chercher n'importe où dans le texte
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                articles.add(new Article(
                    rs.getInt("id"),
                    rs.getString("description"),
                    rs.getDouble("prix"),
                    rs.getDate("date_expiration"),
                    rs.getInt("quantite_stock")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return articles;
    }
    public void ajouter(Article a) {
        String sql = "INSERT INTO Article (description, prix, quantite_stock, date_expiration) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, a.getDescription());
            ps.setDouble(2, a.getPrix());
            ps.setInt(3, a.getQuantite_stock());
            ps.setDate(4, a.getDate_expiration());
            
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
    public void supprimer(int id) {
        String sql = "DELETE FROM Article WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
 // Pour remplir le formulaire de modification
    public Article getById(int id) {
        Article a = null;
        String sql = "SELECT * FROM Article WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                a = new Article(rs.getInt("id"), rs.getString("description"), 
                                rs.getDouble("prix"), rs.getDate("date_expiration"), 
                                rs.getInt("quantite_stock"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return a;
    }

    // Pour enregistrer les changements
    public void modifier(Article a) {
        String sql = "UPDATE Article SET description=?, prix=?, date_expiration=?, quantite_stock=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getDescription());
            ps.setDouble(2, a.getPrix());
            ps.setDate(3, a.getDate_expiration());
            ps.setInt(4, a.getQuantite_stock());
            ps.setInt(5, a.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}