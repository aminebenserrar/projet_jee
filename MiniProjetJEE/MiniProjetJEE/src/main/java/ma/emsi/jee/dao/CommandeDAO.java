package ma.emsi.jee.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import ma.emsi.jee.model.Commande;
import ma.emsi.jee.model.LigneCommande;

public class CommandeDAO {
    public List<Commande> recupererToutesLesCommandes() {
        Map<Integer, Commande> commandesMap = new LinkedHashMap<>();
        String sql = "SELECT c.id, c.date_commande, u.login, a.description, l.quantite " +
                     "FROM Commande c " +
                     "JOIN Utilisateur u ON c.utilisateur_id = u.id " +
                     "JOIN LigneCommande l ON c.id = l.commande_id " +
                     "JOIN Article a ON l.article_id = a.id " +
                     "ORDER BY c.date_commande DESC, c.id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int commandeId = rs.getInt("id");
                Commande commande = commandesMap.get(commandeId);

                if (commande == null) {
                    commande = new Commande();
                    commande.setId(commandeId);
                    commande.setDateCommande(rs.getTimestamp("date_commande"));
                    commande.setClient(rs.getString("login"));
                    commandesMap.put(commandeId, commande);
                }

                LigneCommande ligne = new LigneCommande();
                ligne.setNomArticle(rs.getString("description"));
                ligne.setQuantite(rs.getInt("quantite"));
                commande.getLignes().add(ligne);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return new ArrayList<>(commandesMap.values());
    }

    public boolean enregistrerCommande(Commande cmd) {
        if (cmd == null || cmd.getLignes() == null || cmd.getLignes().isEmpty()) {
            return false;
        }

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            String sqlCmd = "INSERT INTO Commande (date_commande, utilisateur_id) VALUES (?, ?)";
            String sqlLigne = "INSERT INTO LigneCommande (commande_id, article_id, quantite) VALUES (?, ?, ?)";
            String sqlStock = "UPDATE Article SET quantite_stock = quantite_stock - ? " +
                              "WHERE id = ? AND quantite_stock >= ?";

            try (PreparedStatement psCmd = conn.prepareStatement(sqlCmd, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement psLigne = conn.prepareStatement(sqlLigne);
                 PreparedStatement psStock = conn.prepareStatement(sqlStock)) {

                psCmd.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
                psCmd.setInt(2, cmd.getUtilisateurId());
                psCmd.executeUpdate();

                int idCommande = 0;
                try (ResultSet rs = psCmd.getGeneratedKeys()) {
                    if (rs.next()) {
                        idCommande = rs.getInt(1);
                    }
                }

                if (idCommande == 0) {
                    throw new SQLException("Impossible de recuperer l'id de la commande.");
                }

                for (LigneCommande ligne : cmd.getLignes()) {
                    psStock.setInt(1, ligne.getQuantite());
                    psStock.setInt(2, ligne.getIdArticle());
                    psStock.setInt(3, ligne.getQuantite());
                    int stockMisAJour = psStock.executeUpdate();

                    if (stockMisAJour == 0) {
                        conn.rollback();
                        return false;
                    }

                    psLigne.setInt(1, idCommande);
                    psLigne.setInt(2, ligne.getIdArticle());
                    psLigne.setInt(3, ligne.getQuantite());
                    psLigne.executeUpdate();
                }
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
