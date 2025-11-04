package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.CategoryEntity;
import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.entity.RoleEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.service.CategoryService;
import ass.webfruithsf302.service.ProductService;
import ass.webfruithsf302.service.UserService;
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

import java.util.List;

@Controller
public class ProductController {
    @Autowired private UserService userService;
    @Autowired private CategoryService categoryService;
    @Autowired private ProductService productService;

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

    @GetMapping({"/admin/products/delete/{id}", "/staff/products/delete/{id}"})
    public String deleteProduct(@PathVariable("id") Long id, HttpSession session,Model model) {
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



}









