package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.service.CategoryService;
import ass.webfruithsf302.service.InventoryService;
import ass.webfruithsf302.service.ProductService;
import ass.webfruithsf302.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private ProductService productService;
    @Autowired private UserService userService;
    @Autowired private CategoryService categoryService;
    @Autowired private InventoryService inventoryService;

    @GetMapping("/dashboard")
    public String adminDashboard(Model model, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("currentNavbar", "dashboard");
        model.addAttribute("totalProducts", productService.countProducts());
        model.addAttribute("totalUsers", userService.countUsers());
        model.addAttribute("totalCategories", categoryService.countCategories());
        //sẽ được cập nhật sau
        return "management/dashboard";
    }

    @GetMapping("/products")
    public String productsPage(Model model, HttpSession session,
                               @RequestParam(value = "keyword", required = false) String keyword) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("isAdmin", "ADMIN".equalsIgnoreCase(user.getRole().getRoleName()));
        model.addAttribute("currentNavbar", "products");
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("products", productService.searchProductsByName(keyword));
            model.addAttribute("keyword", keyword);
        } else {
            model.addAttribute("products", productService.getAllProducts());
        }
        return "management/products";
    }

    @GetMapping("/categories")
    public String categoriesPage(Model model, HttpSession session,
                                 @RequestParam(value = "keyword", required = false) String keyword) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("isAdmin", "ADMIN".equalsIgnoreCase(user.getRole().getRoleName()));
        model.addAttribute("currentNavbar", "categories");
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("categories", categoryService.searchCategoriesByName(keyword));
            model.addAttribute("keyword", keyword);
        } else {
            model.addAttribute("categories", categoryService.getAllCategories());
        }
        return "management/categories";
    }

    @GetMapping("/users")
    public String usersPage(Model model, HttpSession session,
                            @RequestParam(value = "keyword", required = false) String keyword) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("isAdmin", "ADMIN".equalsIgnoreCase(user.getRole().getRoleName()));
        model.addAttribute("currentNavbar", "users");
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("users", userService.searchUsersByNameOrPhone(keyword));
            model.addAttribute("keyword", keyword);
        } else {
            model.addAttribute("users", userService.getAllUsers());
        }
        return "management/users";
    }

    @GetMapping("/inventories")
    public String inventoriesPage(Model model, HttpSession session,
                                  @RequestParam(value = "keyword", required = false) String keyword) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        model.addAttribute("currentTab", "inventories");

        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("inventories", inventoryService.searchByProductName(keyword));
            model.addAttribute("keyword", keyword);
        } else {
            model.addAttribute("inventories", inventoryService.getAllInventories());
        }

        return "management/inventories";
    }

    @GetMapping("/profile")
    public String profilePage(Model model, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "management/profile";
    }
}