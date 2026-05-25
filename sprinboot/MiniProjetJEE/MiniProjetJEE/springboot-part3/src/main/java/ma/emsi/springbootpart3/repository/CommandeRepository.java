package ma.emsi.springbootpart3.repository;

import java.util.List;
import ma.emsi.springbootpart3.model.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CommandeRepository extends JpaRepository<Commande, Integer> {
    @Query("""
        select distinct c from Commande c
        join fetch c.utilisateur u
        left join fetch c.lignes l
        left join fetch l.article
        order by c.dateCommande desc, c.id desc
        """)
    List<Commande> findAllWithDetails();
}
