package ma.emsi.springbootpart3.service;

import java.util.List;
import ma.emsi.springbootpart3.model.Article;
import ma.emsi.springbootpart3.repository.ArticleRepository;
import org.springframework.stereotype.Service;

@Service
public class ArticleService {
    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<Article> findAll(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return articleRepository.findAllByOrderByIdAsc();
        }
        return articleRepository.findByDescriptionContainingIgnoreCaseOrderByIdAsc(keyword.trim());
    }

    public Article findById(Integer id) {
        return articleRepository.findById(id).orElse(null);
    }

    public void save(Article article) {
        articleRepository.save(article);
    }

    public void delete(Integer id) {
        articleRepository.deleteById(id);
    }
}
