package ma.emsi.jee.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class LigneCommandeId implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "commande_id")
    private int commandeId;

    @Column(name = "article_id")
    private int articleId;

    public LigneCommandeId() {
    }

    public LigneCommandeId(int commandeId, int articleId) {
        this.commandeId = commandeId;
        this.articleId = articleId;
    }

    public int getCommandeId() {
        return commandeId;
    }

    public void setCommandeId(int commandeId) {
        this.commandeId = commandeId;
    }

    public int getArticleId() {
        return articleId;
    }

    public void setArticleId(int articleId) {
        this.articleId = articleId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LigneCommandeId)) {
            return false;
        }
        LigneCommandeId that = (LigneCommandeId) o;
        return commandeId == that.commandeId && articleId == that.articleId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(commandeId, articleId);
    }
}
