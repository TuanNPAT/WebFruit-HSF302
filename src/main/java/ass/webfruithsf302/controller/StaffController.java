package ass.webfruithsf302.controller;


import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
@RequestMapping("/staff")
public class StaffController extends BaseManagementController {

    @GetMapping("/dashboard")
    public String staffDashboard(Model model, HttpSession session) {
        String auth = checkAuthAndSetupModel(model, session, "STAFF");
        if (auth != null) return auth;

        model.addAttribute("currentNavbar", "dashboard");
        model.addAttribute("totalProducts", productService.countProducts());
        model.addAttribute("totalCategories", categoryService.countCategories());
        model.addAttribute("totalUsers", userService.countUsers());
        return "management/dashboard";
    }

    @GetMapping("/products")
    public String productsPage(Model model,
                               HttpSession session,
                               @RequestParam(value = "keyword", required = false) String keyword,
                               @RequestParam(value = "page", defaultValue = "1") int page) {
        String auth = checkAuthAndSetupModel(model, session, "STAFF");
        if (auth != null) return auth;
        setupProductsPage(model, keyword, page);
        return "management/products";
    }


    @GetMapping("/categories")
    public String categoriesPage(Model model, HttpSession session,
                                 @RequestParam(value = "keyword", required = false) String keyword) {
        String auth = checkAuthAndSetupModel(model, session, "STAFF");
        if (auth != null) return auth;
        setupCategoriesPage(model, keyword);
        return "management/categories";
    }

    @GetMapping("/profile")
    public String profilePage(Model model, HttpSession session) {
        String auth = checkAuthAndSetupModel(model, session, "STAFF");
        if (auth != null) return auth;
        model.addAttribute("currentNavbar", "profile");
        return "management/profile";
    }

    @GetMapping("/orders")
    public String ordersPage(Model model,
                             HttpSession session,
                             @RequestParam(value = "keyword", required = false) String keyword,
                             @RequestParam(value = "page", defaultValue = "1") int page) {

        String auth = checkAuthAndSetupModel(model, session, "STAFF");
        if (auth != null) return auth;

        setupOrdersPage(model, keyword, page);

        return "management/orders";
    }

}