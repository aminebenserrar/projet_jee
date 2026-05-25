package ma.emsi.springbootpart3.web;

import ma.emsi.springbootpart3.model.Article;
import ma.emsi.springbootpart3.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ArticleController {
    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/articles")
    public String articles(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("listeArticles", articleService.findAll(keyword));
        model.addAttribute("keyword", keyword);
        return "articles";
    }

    @GetMapping("/articles/new")
    public String newArticle(Model model) {
        model.addAttribute("article", new Article());
        model.addAttribute("mode", "create");
        return "article-form";
    }

    @GetMapping("/articles/edit/{id}")
    public String editArticle(@PathVariable Integer id, Model model) {
        Article article = articleService.findById(id);
        if (article == null) {
            return "redirect:/articles";
        }
        model.addAttribute("article", article);
        model.addAttribute("mode", "edit");
        return "article-form";
    }

    @PostMapping("/articles/save")
    public String saveArticle(@ModelAttribute Article article) {
        if (article.getPrix() <= 0 || article.getQuantiteStock() < 0) {
            return "redirect:/articles?msg=error_data";
        }
        articleService.save(article);
        return "redirect:/articles?msg=success";
    }

    @PostMapping("/articles/delete/{id}")
    public String deleteArticle(@PathVariable Integer id) {
        articleService.delete(id);
        return "redirect:/articles";
    }
}
