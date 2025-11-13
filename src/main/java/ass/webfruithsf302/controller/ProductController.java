package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.CategoryEntity;
import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.entity.RoleEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.service.CategoryService;
import ass.webfruithsf302.service.ProductService;
import ass.webfruithsf302.service.UserService;
import ass.webfruithsf302.service.CartService;
import ass.webfruithsf302.entity.CartEntity;
import ass.webfruithsf302.entity.CartItemEntity;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import ass.webfruithsf302.entity.ReviewEntity;
import ass.webfruithsf302.service.ReviewService;

import java.util.List;

@Controller
public class ProductController {
    @Autowired private UserService userService;
    @Autowired private CategoryService categoryService;
    @Autowired private ProductService productService;
    @Autowired private CartService cartService;
    @Autowired private ReviewService reviewService;

    @ModelAttribute("categories")
    public List<CategoryEntity> getCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping({"/admin/products/add", "/staff/products/add"})
    public String addProduct(Model model, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        model.addAttribute("user", user);
        model.addAttribute("role", role.toLowerCase());
        model.addAttribute("product", new ProductEntity());
        model.addAttribute("currentNavbar", "products");
        return "/products/add";
    }

    @GetMapping({"/admin/products/edit/{id}", "/staff/products/edit/{id}"})
    public String editProduct(@PathVariable("id") Long id, HttpSession session, Model model) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }
        ProductEntity product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/access-denied";
        }
        model.addAttribute("role", role.toLowerCase());
        model.addAttribute("user", user);
        model.addAttribute("product", product);
        model.addAttribute("currentNavbar", "products");
        return "/products/edit";
    }


    @GetMapping({"/admin/products/soft-delete/{id}", "/staff/products/soft-delete/{id}"})
    public String softDeleteProduct(@PathVariable("id") Long id, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        ProductEntity product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/" + role.toLowerCase() + "/products";
        }

        productService.softDeleteProduct(id);
        return "redirect:/" + role.toLowerCase() + "/products";
    }

    @GetMapping({"/admin/products/restore/{id}", "/staff/products/restore/{id}"})
    public String restoreProduct(@PathVariable("id") Long id, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        ProductEntity product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/" + role.toLowerCase() + "/products";
        }

        productService.restoreProduct(id);
        return "redirect:/" + role.toLowerCase() + "/products";
    }

    @GetMapping("/admin/products/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        ProductEntity product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/" + role.toLowerCase() + "/products";
        }

        productService.deleteProduct(id);
        return "redirect:/" + role.toLowerCase() + "/products";
    }

    @PostMapping({"/admin/products/add", "/staff/products/add"})
    public String saveProduct(@Valid @ModelAttribute("product") ProductEntity product, HttpSession session,
                              BindingResult bindingResult) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }
        if (bindingResult.hasErrors()) {
            return "/" + role.toLowerCase() + "/products/add/";
        }
        productService.addProduct(product);
        return "redirect:/" + role.toLowerCase() + "/products";

    }

    @PostMapping({"/admin/products/edit/{id}", "/staff/products/edit/{id}"})
    public String updateProduct(@Valid @PathVariable("id") Long id,
                                @ModelAttribute("product") ProductEntity product,HttpSession session,
                                BindingResult bindingResult) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equals(role) || "STAFF".equals(role))) {
            return "redirect:/access-denied";
        }
        if (bindingResult.hasErrors()) {
            return "/" + role.toLowerCase() + "/products/edit/";
        }
        productService.updateProduct(id, product);
        return "redirect:/" + role.toLowerCase() + "/products";

    }

    @GetMapping("/products/category/{id}")
    public String productsByCategory(@PathVariable("id") Long categoryId,
                                     @RequestParam(defaultValue = "1") int page,
                                     @RequestParam(required = false) String keyword,
                                     Model model, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        int pageSize = 12;
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Page<ProductEntity> productPage = productService.searchProductsByCategory(categoryId, keyword, pageable);

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("user", user);

        CategoryEntity selectedCategory = categoryService.getCategoryById(categoryId);
        if (selectedCategory != null) {
            model.addAttribute("selectedCategoryName", selectedCategory.getName());
            model.addAttribute("selectedCategoryId", selectedCategory.getId());
        }

        // ⭐ SỬA PHẦN NÀY - Tính tổng số lượng sản phẩm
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

    @GetMapping("/product/{id}")
    public String productDetail(@PathVariable("id") Long id, Model model, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");

        ProductEntity product = productService.getProductById(id);
        if (product == null || product.isDeleted()) {
            return "redirect:/home";
        }

        List<ReviewEntity> reviews = reviewService.getReviewsByProductId(id);
        Long totalReviews = reviewService.countReviews(id);
        Double avgRating = reviewService.calculateAvgRating(id);

        model.addAttribute("product", product);
        model.addAttribute("reviews", reviews);
        model.addAttribute("totalReviews", totalReviews);
        model.addAttribute("avgRating", avgRating);
        model.addAttribute("user", user);

        // ⭐ SỬA PHẦN NÀY - Tính tổng số lượng sản phẩm
        if (user != null) {
            CartEntity cart = cartService.getCartByUserID(user.getUserID());
            int totalItems = cart != null ? cart.getItems().stream()
                    .mapToInt(CartItemEntity::getQuantity)
                    .sum() : 0;
            session.setAttribute("cartCount", totalItems);
        } else {
            session.setAttribute("cartCount", 0);
        }

        return "products/detail";
    }

    @PostMapping("/product/{id}/review")
    public String addReview(@PathVariable("id") Long productId,
                            @RequestParam("rating") int rating,
                            @RequestParam("comment") String comment,
                            HttpSession session) {

        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        ProductEntity product = productService.getProductById(productId);
        if (product == null) {
            return "redirect:/home";
        }

        ReviewEntity review = new ReviewEntity();
        review.setProduct(product);
        review.setUser(user);
        review.setRating(rating);
        review.setComment(comment);

        reviewService.saveReview(review);

        return "redirect:/product/" + productId + "#reviews";
    }
}