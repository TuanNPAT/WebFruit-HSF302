package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.CartEntity;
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
        CartEntity cart = user != null ? cartService.getCartByUserID(user.getUserID()) : null;
        model.addAttribute("user", user);
        session.setAttribute("cartCount", cart != null ? cart.getItems().size() : 0);
        return "home";
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }
}
