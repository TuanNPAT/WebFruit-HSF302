package ass.webfruithsf302.controller;


import ass.webfruithsf302.entity.UserEntity;
import jakarta.servlet.http.HttpSession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin")
public class AdminController extends BaseManagementController {

    @GetMapping("/dashboard")
    public String adminDashboard(Model model, HttpSession session) {
        String auth = checkAuthAndSetupModel(model, session, "ADMIN");
        if (auth != null) return auth;

        model.addAttribute("currentNavbar", "dashboard");
        model.addAttribute("totalProducts", productService.countProducts());
        model.addAttribute("totalUsers", userService.countUsers());
        model.addAttribute("totalCategories", categoryService.countCategories());

        // ====== Thêm mới cho Order Dashboard ======
        model.addAttribute("totalOrders", orderService.countOrders());
        model.addAttribute("pendingOrders", orderService.countPendingOrders());
        model.addAttribute("canceledOrders", orderService.countCanceledOrders());
        model.addAttribute("totalRevenue", orderService.getTotalRevenue());
        // =========================================
        return "management/dashboard";
    }

    @GetMapping("/categories")
    public String categoriesPage(Model model, HttpSession session,
                                 @RequestParam(value = "keyword", required = false) String keyword) {
        String auth = checkAuthAndSetupModel(model, session, "ADMIN");
        if (auth != null) return auth;
        setupCategoriesPage(model, keyword);
        return "management/categories";
    }

    @GetMapping("/products")
    public String productsPage(Model model,
                               HttpSession session,
                               @RequestParam(value = "keyword", required = false) String keyword,
                               @RequestParam(value = "page", defaultValue = "1") int page) {
        String auth = checkAuthAndSetupModel(model, session, "ADMIN");
        if (auth != null) return auth;

        setupProductsPage(model, keyword, page);
        return "management/products";
    }

    @GetMapping("/users")
    public String usersPage(Model model,
                            HttpSession session,
                            @RequestParam(value = "keyword", required = false) String keyword,
                            @RequestParam(value = "page", defaultValue = "1") int page) {
        String auth = checkAuthAndSetupModel(model, session, "ADMIN");
        if (auth != null) return auth;

        int pageSize = 10;
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Page<UserEntity> userEntityPage;

        model.addAttribute("currentNavbar", "users");
        if (keyword != null && !keyword.isEmpty()&& !"null".equalsIgnoreCase(keyword)) {
            userEntityPage = userService.searchUsersByNameOrPhoneForManager(keyword, pageable);
            model.addAttribute("keyword", keyword);
        } else {
            userEntityPage = userService.getAllUsersForManager(pageable);
        }
        model.addAttribute("currentNavbar", "users");
        model.addAttribute("users", userEntityPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userEntityPage.getTotalPages());

        return "management/users";
    }

    @GetMapping("/profile")
    public String profilePage(Model model, HttpSession session) {
        String auth = checkAuthAndSetupModel(model, session, "ADMIN");
        if (auth != null) return auth;
        model.addAttribute("currentNavbar", "profile");
        model.addAttribute("isProfileEdit", true);
        return "management/profile";
    }

    @GetMapping("/orders")
    public String ordersPage(Model model,
                             HttpSession session,
                             @RequestParam(value = "keyword", required = false) String keyword,
                             @RequestParam(value = "page", defaultValue = "1") int page) {

        String auth = checkAuthAndSetupModel(model, session, "ADMIN");
        if (auth != null) return auth;

        setupOrdersPage(model, keyword, page);

        return "management/orders";
    }

}