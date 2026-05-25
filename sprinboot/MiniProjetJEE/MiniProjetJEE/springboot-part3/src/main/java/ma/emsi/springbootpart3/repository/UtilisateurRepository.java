package ma.emsi.springbootpart3.repository;

import java.util.Optional;
import ma.emsi.springbootpart3.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {
    Optional<Utilisateur> findByLogin(String login);
}
