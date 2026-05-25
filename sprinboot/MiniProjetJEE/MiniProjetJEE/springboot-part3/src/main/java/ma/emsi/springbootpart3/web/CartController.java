package ma.emsi.springbootpart3.web;

import ma.emsi.springbootpart3.cart.ShoppingCart;
import ma.emsi.springbootpart3.model.Article;
import ma.emsi.springbootpart3.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CartController {
    private final ShoppingCart shoppingCart;
    private final ArticleService articleService;

    public CartController(ShoppingCart shoppingCart, ArticleService articleService) {
        this.shoppingCart = shoppingCart;
        this.articleService = articleService;
    }

    @GetMapping("/panier")
    public String panier(Model model) {
        model.addAttribute("panierItems", shoppingCart.getItems());
        return "panier";
    }

    @PostMapping("/panier/add")
    public String add(@RequestParam Integer idArticle, @RequestParam int quantite) {
        if (quantite <= 0) {
            return "redirect:/articles?msg=error_data";
        }

        Article article = articleService.findById(idArticle);
        if (article == null || article.getQuantiteStock() <= 0) {
            return "redirect:/articles?msg=stock_error";
        }

        int dejaAuPanier = shoppingCart.getItems().stream()
            .filter(item -> item.getArticleId().equals(idArticle))
            .mapToInt(item -> item.getQuantite())
            .sum();

        if (dejaAuPanier + quantite > article.getQuantiteStock()) {
            return "redirect:/articles?msg=stock_error";
        }

        shoppingCart.addArticle(article, quantite);
        return "redirect:/articles?msg=cart_added";
    }

    @PostMapping("/panier/update")
    public String update(@RequestParam Integer idArticle, @RequestParam int quantite) {
        Article article = articleService.findById(idArticle);
        if (quantite > 0 && (article == null || quantite > article.getQuantiteStock())) {
            return "redirect:/panier?msg=stock_error";
        }

        shoppingCart.updateQuantite(idArticle, quantite);
        return "redirect:/panier?msg=updated";
    }

    @PostMapping("/panier/remove")
    public String remove(@RequestParam Integer idArticle) {
        shoppingCart.removeArticle(idArticle);
        return "redirect:/panier?msg=removed";
    }

    @PostMapping("/panier/clear")
    public String clear() {
        shoppingCart.clear();
        return "redirect:/panier?msg=cleared";
    }
}
