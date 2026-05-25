package ma.emsi.springbootpart3.cart;

import java.util.ArrayList;
import java.util.List;
import ma.emsi.springbootpart3.model.Article;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class ShoppingCart {
    private final List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems() {
        return items;
    }

    public void addArticle(Article article, int quantite) {
        CartItem existing = findItem(article.getId());
        if (existing == null) {
            items.add(new CartItem(article.getId(), article.getDescription(), quantite, article.getPrix()));
            return;
        }

        existing.setQuantite(existing.getQuantite() + quantite);
        existing.setPrixUnitaire(article.getPrix());
        existing.setNomArticle(article.getDescription());
    }

    public void updateQuantite(Integer articleId, int quantite) {
        CartItem item = findItem(articleId);
        if (item == null) {
            return;
        }
        if (quantite <= 0) {
            removeArticle(articleId);
            return;
        }
        item.setQuantite(quantite);
    }

    public void removeArticle(Integer articleId) {
        items.removeIf(item -> item.getArticleId().equals(articleId));
    }

    public void clear() {
        items.clear();
    }

    public int getCount() {
        return items.stream().mapToInt(CartItem::getQuantite).sum();
    }

    public double getTotal() {
        return items.stream().mapToDouble(CartItem::getSousTotal).sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    private CartItem findItem(Integer articleId) {
        return items.stream()
            .filter(item -> item.getArticleId().equals(articleId))
            .findFirst()
            .orElse(null);
    }
}
