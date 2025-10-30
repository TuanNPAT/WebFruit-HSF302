package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.CategoryEntity;
import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.service.CategoryService;
import ass.webfruithsf302.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @ModelAttribute("categories")
    public List<CategoryEntity> getCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/home")
    public String home(Model model, HttpSession session) {
        if (session.getAttribute("username") == null) {
            session.setAttribute("username", "TestUser");
            session.removeAttribute("username"); // test header chưa login
        }

        List<ProductEntity> products = productService.getAllProducts();
        model.addAttribute("products", products);

        return "home";
    }
}
