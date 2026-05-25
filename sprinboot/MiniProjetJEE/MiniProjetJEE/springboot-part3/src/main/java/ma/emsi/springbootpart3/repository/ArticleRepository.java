package ma.emsi.springbootpart3.repository;

import java.util.List;
import ma.emsi.springbootpart3.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Integer> {
    List<Article> findByDescriptionContainingIgnoreCaseOrderByIdAsc(String keyword);

    List<Article> findAllByOrderByIdAsc();
}
