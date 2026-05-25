package ma.emsi.jee.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "LigneCommande")
public class LigneCommande {
    @EmbeddedId
    private LigneCommandeId id = new LigneCommandeId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("commandeId")
    @JoinColumn(name = "commande_id", nullable = false)
    private Commande commande;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("articleId")
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    @Transient
    private String nomArticle;

    @Column(name = "quantite", nullable = false)
    private int quantite;

    @Transient
    private double prixUnitaire;

    public LigneCommande() {
    }

    public LigneCommande(int idArticle, int quantite, double prixUnitaire) {
        this.id.setArticleId(idArticle);
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    public LigneCommandeId getId() {
        return id;
    }

    public void setId(LigneCommandeId id) {
        this.id = id;
    }

    public int getIdArticle() {
        if (article != null) {
            return article.getId();
        }
        return id != null ? id.getArticleId() : 0;
    }

    public void setIdArticle(int idArticle) {
        if (id == null) {
            id = new LigneCommandeId();
        }
        id.setArticleId(idArticle);
    }

    public String getNomArticle() {
        if (nomArticle != null) {
            return nomArticle;
        }
        return article != null ? article.getDescription() : null;
    }

    public void setNomArticle(String nomArticle) {
        this.nomArticle = nomArticle;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getPrixUnitaire() {
        if (prixUnitaire > 0) {
            return prixUnitaire;
        }
        return article != null ? article.getPrix() : 0;
    }

    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    public Article getArticle() {
        return article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }
}
