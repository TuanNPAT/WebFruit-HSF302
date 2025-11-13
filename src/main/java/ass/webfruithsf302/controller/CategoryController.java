package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.CategoryEntity;
import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.service.CategoryService;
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

@Controller
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping({"/admin/categories/add", "/staff/categories/add"})
    public String addProduct(Model model, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        model.addAttribute("user", user);
        model.addAttribute("role", role.toLowerCase());
        model.addAttribute("category", new CategoryEntity());
        model.addAttribute("currentNavbar", "categories");
        return "/categories/add";
    }

    @GetMapping({"/admin/categories/edit/{id}", "/staff/categories/edit/{id}"})
    public String editProduct(@PathVariable("id") Long id, HttpSession session, Model model) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }
        CategoryEntity category = categoryService.getCategoryById(id);
        if (category == null) {
            return "redirect:/access-denied";
        }
        model.addAttribute("role", role.toLowerCase());
        model.addAttribute("user", user);
        model.addAttribute("category", category);
        model.addAttribute("currentNavbar", "categories");
        return "/categories/edit";
    }
    @PostMapping({"/admin/categories/add", "/staff/categories/add"})
    public String saveProduct(@Valid @ModelAttribute("category") CategoryEntity category, HttpSession session,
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
            return "/" + role.toLowerCase() + "/categories/add/";
        }
        categoryService.addCategory(category);
        return "redirect:/" + role.toLowerCase() + "/categories";

    }


    @PostMapping({"/admin/categories/edit/{id}", "/staff/categories/edit/{id}"})
    public String updateProduct(@Valid @PathVariable("id") Long id,
                                @ModelAttribute("category") CategoryEntity category,HttpSession session,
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
            return "/" + role.toLowerCase() + "/categories/edit/";
        }
        categoryService.updateCategory(id, category);
        return "redirect:/" + role.toLowerCase() + "/categories";
    }

    @GetMapping({"/admin/categories/soft-delete/{id}", "/staff/categories/soft-delete/{id}"})
    public String softDeleteCategory(@PathVariable("id") Long id, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        CategoryEntity category = categoryService.getCategoryById(id);
        if (category == null) {
            return "redirect:/" + role.toLowerCase() + "/categories";
        }

        categoryService.softDeleteCategory(id);
        return "redirect:/" + role.toLowerCase() + "/categories";
    }

    @GetMapping({"/admin/categories/restore/{id}", "/staff/categories/restore/{id}"})
    public String restoreCategory(@PathVariable("id") Long id, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        CategoryEntity category = categoryService.getCategoryById(id);
        if (category == null) {
            return "redirect:/" + role.toLowerCase() + "/categories";
        }

        categoryService.restoreCategory(id);
        return "redirect:/" + role.toLowerCase() + "/categories";
    }

    @GetMapping("/admin/categories/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id, HttpSession session,Model model) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }
        CategoryEntity category = categoryService.getCategoryById(id);
        if (category == null) {
            return "redirect:/access-denied";
        }
        model.addAttribute("role", role.toLowerCase());
        categoryService.deleteCategory(category);
        return "redirect:/" + role.toLowerCase() + "/categories";

    }

}
