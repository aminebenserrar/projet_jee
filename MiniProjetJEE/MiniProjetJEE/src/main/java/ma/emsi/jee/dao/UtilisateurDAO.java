package ma.emsi.jee.dao;

import java.sql.*;
import ma.emsi.jee.model.Utilisateur;

public class UtilisateurDAO {
    
    /**
     * Vérifie les identifiants et retourne l'objet Utilisateur complet
     * Retourne null si l'authentification échoue
     */
    public Utilisateur valider(String login, String password) {
        // On récupère l'id et le role en plus du login
        String query = "SELECT id, login, role FROM Utilisateur WHERE login = ? AND password = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, login);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                // On crée l'objet avec les données de la base
                Utilisateur user = new Utilisateur();
                user.setId(rs.getInt("id"));
                user.setLogin(rs.getString("login"));
                user.setRole(rs.getString("role"));
                return user;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Utilisateur non trouvé ou erreur
    }
}
