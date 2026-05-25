package ma.emsi.springbootpart3.cart;

public class CartItem {
    private Integer articleId;
    private String nomArticle;
    private int quantite;
    private double prixUnitaire;

    public CartItem() {
    }

    public CartItem(Integer articleId, String nomArticle, int quantite, double prixUnitaire) {
        this.articleId = articleId;
        this.nomArticle = nomArticle;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    public Integer getArticleId() {
        return articleId;
    }

    public void setArticleId(Integer articleId) {
        this.articleId = articleId;
    }

    public String getNomArticle() {
        return nomArticle;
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
        return prixUnitaire;
    }

    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public double getSousTotal() {
        return prixUnitaire * quantite;
    }
}
