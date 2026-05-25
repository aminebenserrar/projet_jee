package ma.emsi.springbootpart3.web;

import ma.emsi.springbootpart3.cart.ShoppingCart;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAttributes {
    private final ShoppingCart shoppingCart;

    public GlobalModelAttributes(ShoppingCart shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    @ModelAttribute("cartCount")
    public int cartCount() {
        return shoppingCart.getCount();
    }

    @ModelAttribute("cartTotal")
    public double cartTotal() {
        return shoppingCart.getTotal();
    }
}
