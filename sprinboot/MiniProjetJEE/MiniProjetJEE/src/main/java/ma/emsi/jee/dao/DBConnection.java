package ma.emsi.jee.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    
    // On met la variable en 'static' pour qu'elle soit accessible par la méthode getConnection()
    // REMPLACE 'TON_MOT_DE_PASSE' par ton vrai mot de passe SQL Server (celui du compte sa)
	private static String url = "jdbc:sqlserver://localhost:1433;databaseName=miniprojet_jee;user=sa;password=TonMotDePasse123;encrypt=true;trustServerCertificate=true;";
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Chargement du driver
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            // Tentative de connexion
            connection = DriverManager.getConnection(url);
            
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Erreur : Driver JDBC introuvable dans le classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ Erreur : Impossible de se connecter à SQL Server. Vérifie le login/pass sa.");
            e.printStackTrace();
        }
        return connection;
    }
}