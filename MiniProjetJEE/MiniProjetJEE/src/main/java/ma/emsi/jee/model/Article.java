package ma.emsi.jee.model;

import java.sql.Date;

public class Article {
    private int id;
    private String description;
    private double prix;
    private Date date_expiration;
    private int quantite_stock;

    public Article() {}

    public Article(int id, String description, double prix, Date date_expiration, int quantite_stock) {
        this.id = id;
        this.description = description;
        this.prix = prix;
        this.date_expiration = date_expiration;
        this.quantite_stock = quantite_stock;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
    public Date getDate_expiration() { return date_expiration; }
    public void setDate_expiration(Date date_expiration) { this.date_expiration = date_expiration; }
    public int getQuantite_stock() { return quantite_stock; }
    public void setQuantite_stock(int quantite_stock) { this.quantite_stock = quantite_stock; }
}