package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.CartEntity;
import ass.webfruithsf302.entity.CartItemEntity;
import ass.webfruithsf302.entity.CategoryEntity;
import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.service.CartService;
import ass.webfruithsf302.service.CategoryService;
import ass.webfruithsf302.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @Autowired
    private CartService cartService;

    @ModelAttribute("categories")
    public List<CategoryEntity> getCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/home")
    public String home(Model model, HttpSession session,
                       @RequestParam(defaultValue = "1") int page) {
        UserEntity user = (UserEntity) session.getAttribute("user");

        int pageSize = 12;
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Page<ProductEntity> productPage = productService.getAllProducts(pageable);

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("user", user);

        // ⭐ SỬA PHẦN NÀY - Tính tổng số lượng sản phẩm thay vì số loại
        if (user != null) {
            CartEntity cart = cartService.getCartByUserID(user.getUserID());
            int totalItems = cart != null ? cart.getItems().stream()
                    .mapToInt(CartItemEntity::getQuantity)
                    .sum() : 0;
            session.setAttribute("cartCount", totalItems);
        } else {
            session.setAttribute("cartCount", 0);
        }

        return "home";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword,
                         @RequestParam(defaultValue = "1") int page,
                         Model model,
                         HttpSession session) {

        UserEntity user = (UserEntity) session.getAttribute("user");

        int pageSize = 12;
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Page<ProductEntity> productPage = productService.searchProductsByName(keyword, pageable);

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategoryId", null);
        model.addAttribute("selectedCategoryName", null);
        model.addAttribute("user", user);

        // --- Cart Count như home ---
        if (user != null) {
            CartEntity cart = cartService.getCartByUserID(user.getUserID());
            int totalItems = cart != null ? cart.getItems().stream()
                    .mapToInt(CartItemEntity::getQuantity)
                    .sum() : 0;
            session.setAttribute("cartCount", totalItems);
        } else {
            session.setAttribute("cartCount", 0);
        }

        return "home"; // ⭐ DÙNG CHUNG TRANG HOME
    }

}