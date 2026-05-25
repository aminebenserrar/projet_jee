package ma.emsi.jee.dao;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {
        System.out.println("--- Démarrage du test de connexion ---");
        
        Connection conn = DBConnection.getConnection();
        
        if (conn != null) {
            System.out.println("🚀 Félicitations ! Tout fonctionne, tu peux commencer ton projet.");
        } else {
            System.out.println("❌ Le test a échoué. Vérifie les messages d'erreur ci-dessus.");
        }
    }
}