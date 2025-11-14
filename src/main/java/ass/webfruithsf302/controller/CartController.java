package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.CartEntity;
import ass.webfruithsf302.entity.CartItemEntity;
import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.repository.CartRepository;
import ass.webfruithsf302.service.CartItemService;
import ass.webfruithsf302.service.CartService;
import ass.webfruithsf302.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.HashMap;
import java.util.Map;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class CartController extends BaseManagementController {
    @Autowired
    private CartService cartService;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private CartItemService cartItemService;
    @Autowired
    private ProductService productService;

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

    @PostMapping("/cart/add/{productId}")
    public String addToCart(@PathVariable Long productId,
                            @RequestParam(defaultValue = "1") int quantity,
                            HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        ProductEntity product = productService.getProductById(productId);

        if (product == null || user == null) return "redirect:/login";

        CartEntity cart = cartService.getCartByUserID(user.getUserID());
        CartItemEntity existingItem = cartItemService.getCartItemByCartAndProduct(cart, product);

        if (existingItem != null) {
            int newQuantity = existingItem.getQuantity() + quantity;
            existingItem.setQuantity(newQuantity);
            cartItemService.addCartItem(existingItem);
        } else {
            CartItemEntity cartItem = new CartItemEntity();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cartItem.setUnitPrice(product.getPrice());
            cartItemService.addCartItem(cartItem);
        }

        // ⭐ CẬP NHẬT SỐ LƯỢNG - Tính tổng số sản phẩm
        updateCartCountInSession(session, user);

        return "redirect:/cart";
    }

    @PostMapping("/cart/remove/{id}")
    public String removeFromCart(@PathVariable Long id, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        CartEntity cart = cartService.getCartByUserID(user.getUserID());
        cartItemService.removeCartItem(cart, cartItemService.getCartItem(id));

        // ⭐ SỬA PHẦN NÀY - Tính tổng số sản phẩm
        updateCartCountInSession(session, user);

        return "redirect:/cart";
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

        // ⭐ SỬA PHẦN NÀY - Tính tổng số sản phẩm
        updateCartCountInSession(session, user);

        return "redirect:/cart";
    }

    @GetMapping("/api/cart/count")
    @ResponseBody
    public Map<String, Integer> getCartCount(HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");

        Map<String, Integer> response = new HashMap<>();

        if (user != null) {
            CartEntity cart = cartService.getCartByUserID(user.getUserID());
            if (cart != null) {
                int totalItems = cart.getItems().stream()
                        .mapToInt(CartItemEntity::getQuantity)
                        .sum();
                response.put("count", totalItems);
            } else {
                response.put("count", 0);
            }
        } else {
            response.put("count", 0);
        }

        return response;
    }

    // ⭐ HELPER METHOD - Cập nhật số lượng giỏ hàng trong session
    private void updateCartCountInSession(HttpSession session, UserEntity user) {
        if (user != null) {
            CartEntity cart = cartService.getCartByUserID(user.getUserID());
            int totalItems = cart != null ? cart.getItems().stream()
                    .mapToInt(CartItemEntity::getQuantity)
                    .sum() : 0;
            session.setAttribute("cartCount", totalItems);
        } else {
            session.setAttribute("cartCount", 0);
        }
    }
}