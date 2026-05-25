package ma.emsi.springbootpart3.web;

import ma.emsi.springbootpart3.cart.ShoppingCart;
import ma.emsi.springbootpart3.service.CommandeService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CommandeController {
    private final CommandeService commandeService;
    private final ShoppingCart shoppingCart;

    public CommandeController(CommandeService commandeService, ShoppingCart shoppingCart) {
        this.commandeService = commandeService;
        this.shoppingCart = shoppingCart;
    }

    @PostMapping("/commander")
    public String commander(Authentication authentication) {
        if (shoppingCart.isEmpty()) {
            return "redirect:/panier?msg=empty";
        }

        boolean success = commandeService.passerCommande(authentication.getName(), shoppingCart);
        if (!success) {
            return "redirect:/panier?msg=stock_error";
        }

        return "redirect:/articles?msg=order_success";
    }

    @GetMapping("/historique")
    public String historique(Model model) {
        model.addAttribute("commandes", commandeService.findHistorique());
        return "historique";
    }
}
