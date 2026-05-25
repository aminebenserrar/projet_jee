package ma.emsi.jee.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Commande {
    private int id;
    private int utilisateurId;
    private String client; // Sera utilisé pour stocker le login dans l'historique
    private Date dateCommande;
    private List<LigneCommande> lignes = new ArrayList<>();

    // Constructeur vide (Indispensable pour le DAO)
    public Commande() {}

    // Constructeur avec ID (Utile pour la Servlet)
    public Commande(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    // --- GETTERS ET SETTERS ---
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(int utilisateurId) { this.utilisateurId = utilisateurId; }

    public String getClient() { return client; }
    public void setClient(String client) { this.client = client; }

    public Date getDateCommande() { return dateCommande; }
    public void setDateCommande(Date dateCommande) { this.dateCommande = dateCommande; }

    public List<LigneCommande> getLignes() { return lignes; }
    public void setLignes(List<LigneCommande> lignes) { this.lignes = lignes; }
}