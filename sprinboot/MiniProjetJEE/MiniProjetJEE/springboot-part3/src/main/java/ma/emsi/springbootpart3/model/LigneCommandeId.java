package ma.emsi.springbootpart3.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class LigneCommandeId implements Serializable {
    @Column(name = "commande_id")
    private Integer commandeId;

    @Column(name = "article_id")
    private Integer articleId;

    public LigneCommandeId() {
    }

    public LigneCommandeId(Integer commandeId, Integer articleId) {
        this.commandeId = commandeId;
        this.articleId = articleId;
    }

    public Integer getCommandeId() {
        return commandeId;
    }

    public void setCommandeId(Integer commandeId) {
        this.commandeId = commandeId;
    }

    public Integer getArticleId() {
        return articleId;
    }

    public void setArticleId(Integer articleId) {
        this.articleId = articleId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LigneCommandeId that)) {
            return false;
        }
        return Objects.equals(commandeId, that.commandeId) && Objects.equals(articleId, that.articleId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(commandeId, articleId);
    }
}
