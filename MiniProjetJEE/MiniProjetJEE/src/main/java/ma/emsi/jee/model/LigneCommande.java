package ma.emsi.jee.model;

public class LigneCommande {
    private int idArticle;
    private String nomArticle; // Utile pour l'affichage
    private int quantite;
    private double prixUnitaire;

    // SOLUTION : Ajoute ce constructeur vide
    public LigneCommande() {}

    public LigneCommande(int idArticle, int quantite, double prixUnitaire) {
        this.idArticle = idArticle;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    // Getters et Setters
    public int getIdArticle() { return idArticle; }
    public void setIdArticle(int idArticle) { this.idArticle = idArticle; }

    public String getNomArticle() { return nomArticle; }
    public void setNomArticle(String nomArticle) { this.nomArticle = nomArticle; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
}