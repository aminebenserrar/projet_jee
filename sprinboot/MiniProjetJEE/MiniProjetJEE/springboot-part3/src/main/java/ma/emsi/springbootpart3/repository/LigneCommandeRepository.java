package ma.emsi.springbootpart3.repository;

import ma.emsi.springbootpart3.model.LigneCommande;
import ma.emsi.springbootpart3.model.LigneCommandeId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LigneCommandeRepository extends JpaRepository<LigneCommande, LigneCommandeId> {
}
