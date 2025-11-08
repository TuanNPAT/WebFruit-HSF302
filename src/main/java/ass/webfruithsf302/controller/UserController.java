package ass.webfruithsf302.controller;


import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.entity.RoleEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.service.RoleService;
import ass.webfruithsf302.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
public class UserController {
    @Autowired private RoleService roleService;
    @Autowired private UserService userService;

    @ModelAttribute("roles")
    public List<RoleEntity> getRoles() {return roleService.getAllRoles();}

    @GetMapping("/admin/users/add")
    public String addProduct(Model model, HttpSession session) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (user == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        model.addAttribute("user", new UserEntity());
        model.addAttribute("role", role.toLowerCase());
        model.addAttribute("currentNavbar", "users");
        return "/users/add";
    }

    @PostMapping("/admin/users/add")
    public String saveUser(@Valid @ModelAttribute("user") UserEntity newUser,
                           BindingResult bindingResult,
                           HttpSession session, Model model) {
        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (currentUser == null) {
            return "redirect:/login";
        }
        if (!("ADMIN".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        if (bindingResult.hasErrors()) {
            return "/" + role.toLowerCase() + "/users/add/";
        }
        model.addAttribute("currentNavbar", "profile");
        userService.addUser(newUser);
        return "redirect:/" + role.toLowerCase() + "/users";

    }

    @GetMapping("/admin/users/edit/{id}")
    public String editUser(@PathVariable("id") Long id, HttpSession session, Model model) {
        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (currentUser == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        UserEntity user = userService.getUserById(id);
        if (user == null) {
            return "redirect:/access-denied";
        }

        model.addAttribute("role", role.toLowerCase());
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("user", user);
        model.addAttribute("roles", roleService.getAllRoles());
        model.addAttribute("currentNavbar", "users");
        model.addAttribute("isProfileEdit", false);
        return "/users/edit";
    }

    @GetMapping({"/admin/profile/edit", "/staff/profile/edit"})
    public String editProfile(HttpSession session, Model model) {
        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");

        if (currentUser == null) return "redirect:/login";

        // Đưa user hiện tại lên form edit
        model.addAttribute("user", currentUser);
        model.addAttribute("currentNavbar", "profile");
        model.addAttribute("role", role.toLowerCase());
        model.addAttribute("isProfileEdit", true);

        return "/users/edit";
    }


    @PostMapping({"/admin/users/edit/{id}", "/admin/profile/edit", "/staff/profile/edit"})
    public String updateUser(
            @PathVariable(value = "id", required = false) Long id,
            @ModelAttribute("user") UserEntity updatedUser,
            @RequestParam(required = false) String newPassword,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {

        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");

        if (currentUser == null) return "redirect:/login";

        // ✅ Nếu là profile page (tức không có {id})
        boolean isProfileEdit = (id == null);

        // ⚙️ Xác định userId cần cập nhật
        Long userIdToUpdate = isProfileEdit ? currentUser.getUserID() : id;

        // ❌ Staff không được chỉnh người khác
        if (!"ADMIN".equalsIgnoreCase(role) && !isProfileEdit) {
            return "redirect:/access-denied";
        }

        if (bindingResult.hasErrors()) {
            System.out.println("hasErrors = " + bindingResult.hasErrors());
            bindingResult.getAllErrors().forEach(e -> System.out.println(e.toString()));
            model.addAttribute("role", role.toLowerCase());
            model.addAttribute("currentUser", currentUser);
            if (!isProfileEdit) model.addAttribute("roles", roleService.getAllRoles());
            return "/users/edit"; // Trả lại form
        }

        // ✅ Gọi service update
        userService.updateUser(userIdToUpdate, updatedUser, newPassword);

        // ✅ Redirect phù hợp
        if (isProfileEdit) {
            return "redirect:/" + role.toLowerCase() + "/profile?success=Thông+tinn+cá+nhân+đã+được+cập+nhật";
        } else {

            return "redirect:/admin/users?success=User+updated+successfully";
        }
    }

}
