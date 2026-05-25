package ma.emsi.springbootpart3.service;

import java.time.LocalDateTime;
import java.util.List;
import ma.emsi.springbootpart3.cart.CartItem;
import ma.emsi.springbootpart3.cart.ShoppingCart;
import ma.emsi.springbootpart3.model.Article;
import ma.emsi.springbootpart3.model.Commande;
import ma.emsi.springbootpart3.model.LigneCommande;
import ma.emsi.springbootpart3.model.LigneCommandeId;
import ma.emsi.springbootpart3.model.Utilisateur;
import ma.emsi.springbootpart3.repository.ArticleRepository;
import ma.emsi.springbootpart3.repository.CommandeRepository;
import ma.emsi.springbootpart3.repository.LigneCommandeRepository;
import ma.emsi.springbootpart3.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CommandeService {
    private final CommandeRepository commandeRepository;
    private final LigneCommandeRepository ligneCommandeRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final ArticleRepository articleRepository;

    public CommandeService(
        CommandeRepository commandeRepository,
        LigneCommandeRepository ligneCommandeRepository,
        UtilisateurRepository utilisateurRepository,
        ArticleRepository articleRepository
    ) {
        this.commandeRepository = commandeRepository;
        this.ligneCommandeRepository = ligneCommandeRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.articleRepository = articleRepository;
    }

    public List<Commande> findHistorique() {
        return commandeRepository.findAllWithDetails();
    }

    @Transactional
    public boolean passerCommande(String login, ShoppingCart cart) {
        if (cart == null || cart.isEmpty()) {
            return false;
        }

        Utilisateur utilisateur = utilisateurRepository.findByLogin(login).orElse(null);
        if (utilisateur == null) {
            return false;
        }

        for (CartItem item : cart.getItems()) {
            Article article = articleRepository.findById(item.getArticleId()).orElse(null);
            if (article == null || article.getQuantiteStock() < item.getQuantite()) {
                return false;
            }
        }

        Commande commande = new Commande();
        commande.setUtilisateur(utilisateur);
        commande.setDateCommande(LocalDateTime.now());
        commande = commandeRepository.saveAndFlush(commande);

        for (CartItem item : cart.getItems()) {
            Article article = articleRepository.findById(item.getArticleId()).orElse(null);
            article.setQuantiteStock(article.getQuantiteStock() - item.getQuantite());

            LigneCommande ligne = new LigneCommande();
            ligne.setId(new LigneCommandeId(commande.getId(), article.getId()));
            ligne.setCommande(commande);
            ligne.setArticle(article);
            ligne.setQuantite(item.getQuantite());
            ligneCommandeRepository.save(ligne);
            commande.getLignes().add(ligne);
        }

        cart.clear();
        return true;
    }
}
