package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.CartEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.repository.CartRepository;
import ass.webfruithsf302.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class CartController extends BaseManagementController {
    @Autowired
    private CartService cartService;
    @Autowired
    private CartRepository cartRepository;

    @GetMapping("/cart")
    public String cartPage(Model model, HttpSession session){

        String auth = checkLogin(model, session);
        if (auth != null) return auth;

        UserEntity user = (UserEntity) session.getAttribute("user");

        CartEntity cart = cartService.getCartByUserID(user.getUserID());
        BigDecimal totalPrice = cartService.calculateTotalPrice(cart);
        model.addAttribute("cart", cart);
        model.addAttribute("currentNavbar", "cart");
        model.addAttribute("totalPrice", totalPrice);

        return "management/cart";
    }

    @PostMapping("/cart/remove/{id}")
    public String removeFromCart(@PathVariable Long id, HttpSession session) {
        return "management/cart";
    }

    @PostMapping("/cart/checkout")
    public String checkout(@RequestParam List<Long> selectedItems, HttpSession session) {
        return "management/cart";
    }

    @PostMapping("/cart/update/{id}")
    public String updateQuantity(@PathVariable Long id,
                                 @RequestParam String action,
                                 HttpSession session) {

        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        cartService.updateItemQuantity(id, action);

        CartEntity updatedCart = cartService.getCartByUserID(user.getUserID());
        session.setAttribute("cart", updatedCart);

        return "redirect:/cart";
    }

}
