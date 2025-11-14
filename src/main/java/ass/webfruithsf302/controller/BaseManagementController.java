package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.OrderEntity;
import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.service.CategoryService;
import ass.webfruithsf302.service.OrderService;
import ass.webfruithsf302.service.ProductService;
import ass.webfruithsf302.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

@Component
public abstract class BaseManagementController {

    @Autowired protected ProductService productService;
    @Autowired protected UserService userService;
    @Autowired protected CategoryService categoryService;
    @Autowired protected OrderService orderService;

    /** Kiểm tra quyền truy cập của role cụ thể */
    protected String checkAuthAndSetupModel(Model model, HttpSession session, String requiredRole) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");

        if (user == null) {
            return "redirect:/login";
        }

        if (!requiredRole.equalsIgnoreCase(role)) {
            return "redirect:/access-denied";
        }

        model.addAttribute("user", user);
        model.addAttribute("role", role.toLowerCase());
        return null;
    }

    /** Kiểm tra đã login chưa */
    protected String checkLogin(Model model, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return null;
    }

    /** Logic chung cho product list */
    protected void setupProductsPage(Model model, String keyword, int page) {
        model.addAttribute("currentNavbar", "products");

        int pageSize = 10;
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Page<ProductEntity> productPage;

        if (keyword != null && !keyword.isEmpty() && !"null".equalsIgnoreCase(keyword)) {
            productPage = productService.searchProductsByNameForManager(keyword, pageable);
            model.addAttribute("keyword", keyword);
        } else {
            productPage = productService.getAllProductsForManager(pageable);
        }

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
    }

    protected void setupOrdersPage(Model model, String keyword, int page) {
        model.addAttribute("currentNavbar", "orders");

        int pageSize = 10;
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Page<OrderEntity> orderPage;

        if (keyword != null && !keyword.isEmpty() && !"null".equalsIgnoreCase(keyword)) {
            orderPage = orderService.searchOrders(keyword, pageable);
            model.addAttribute("keyword", keyword);
        } else {
            orderPage = orderService.getAllOrders(pageable);
        }

        model.addAttribute("orders", orderPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", orderPage.getTotalPages());
    }



    /** Logic chung cho categories page */
    protected void setupCategoriesPage(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        model.addAttribute("currentNavbar", "categories");
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("categories", categoryService.searchCategoriesByNameForManager(keyword));
            model.addAttribute("keyword", keyword);
        } else {
            model.addAttribute("categories", categoryService.getAllCategoriesForManager());
        }
    }
}