package ass.webfruithsf302.controller;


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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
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
    @GetMapping("/admin/users/soft-delete/{id}")
    public String softDeleteUser(@PathVariable("id") Long id, HttpSession session) {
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
            return "redirect:/" + role.toLowerCase() + "/users";
        }

        userService.softDeleteUser(id);
        return "redirect:/" + role.toLowerCase() + "/users";
    }

    @GetMapping("/admin/users/restore/{id}")
    public String restoreUser(@PathVariable("id") Long id, HttpSession session) {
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
            return "redirect:/" + role.toLowerCase() + "/users";
        }

        userService.restoreUser(id);
        return "redirect:/" + role.toLowerCase() + "/users";
    }


    @GetMapping("/admin/users/edit/{id}")
    public String editUser(@PathVariable("id") Long id, HttpSession session, Model model, RedirectAttributes redirectAttrs) {
        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");
        if (currentUser == null) {
            return "redirect:/login";
        }

        if (!("ADMIN".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        // ❌ CHẶN CHỈNH SỬA ID 1 VÀ ID HIỆN TẠI
        if (id.equals(1L)) {
            redirectAttrs.addFlashAttribute("error", "Không thể chỉnh sửa tài khoản quản trị viên cấp cao.");
            return "redirect:/admin/users";
        }

        if (id.equals(currentUser.getUserID())) {
            redirectAttrs.addFlashAttribute("error", "Không thể chỉnh sửa tài khoản đang đăng nhập.");
            return "redirect:/admin/users";
        }

        UserEntity user = userService.getUserById(id);
        if (user == null) {
            return "redirect:/access-denied";
        }

        model.addAttribute("role", role.toLowerCase());
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("user", user);
        model.addAttribute("currentNavbar", "users");
        model.addAttribute("isProfileEdit", false);
        return "/users/edit";
    }

    @PostMapping("/admin/users/edit/{id}")
    public String updateUserByAdmin(
            @PathVariable("id") Long id,
            @ModelAttribute("user") UserEntity updatedUser,
            @RequestParam(required = false) String newPassword,
            BindingResult bindingResult,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttrs) {

        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");

        if (currentUser == null) return "redirect:/login";

        // ❌ CHẶN CHỈNH SỬA ID 1 VÀ ID HIỆN TẠI
        if (id.equals(1L)) {
            redirectAttrs.addFlashAttribute("error", "Không thể chỉnh sửa tài khoản quản trị viên cấp cao.");
            return "redirect:/admin/users";
        }

        if (id.equals(currentUser.getUserID())) {
            redirectAttrs.addFlashAttribute("error", "Không thể chỉnh sửa tài khoản đang đăng nhập.");
            return "redirect:/admin/users";
        }

        // ❌ Staff không được chỉnh người khác
        if (!"ADMIN".equalsIgnoreCase(role)) {
            return "redirect:/access-denied";
        }

        if (bindingResult.hasErrors()) {
            System.out.println("hasErrors = " + bindingResult.hasErrors());
            bindingResult.getAllErrors().forEach(e -> System.out.println(e.toString()));
            model.addAttribute("role", role.toLowerCase());
            model.addAttribute("currentUser", currentUser);
            model.addAttribute("roles", roleService.getAllRoles());
            model.addAttribute("isProfileEdit", false); // Thêm flag để view phân biệt
            return "/users/edit";
        }

        // ✅ Gọi service update
        userService.updateUser(id, updatedUser, newPassword);

        return "redirect:/admin/users?success=User+updated+successfully";
    }

    @GetMapping("/admin/users/delete/{id}")
    public String deleteUser(@PathVariable Long id, HttpSession session, RedirectAttributes redirectAttrs) {
        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        if (currentUser == null) {
            return "redirect:/login";
        }

        if (id.equals(currentUser.getUserID())) {
            redirectAttrs.addFlashAttribute("error", "Không thể xóa tài khoản đang đăng nhập.");
            return "redirect:/admin/users";
        }

        if (id.equals(1L)) {
            redirectAttrs.addFlashAttribute("error", "Không thể xóa tài khoản quản trị viên cấp cao.");
            return "redirect:/admin/users";
        }

        UserEntity user = userService.getUserById(id);
        if (user == null) {
            redirectAttrs.addFlashAttribute("error", "Người dùng không tồn tại.");
            return "redirect:/admin/users";
        }

        try {
            userService.deleteUser(id);
            redirectAttrs.addFlashAttribute("success", "Người dùng đã được xóa thành công.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("error", "Đã xảy ra lỗi khi xóa người dùng.");
        }

        return "redirect:/admin/users";
    }


    @GetMapping({"/admin/profile/edit", "/staff/profile/edit"})
    public String editAdminProfile(HttpSession session, Model model) {
        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");

        // ✅ Kiểm tra đăng nhập
        if (currentUser == null) {
            return "redirect:/login";
        }

        // ✅ Chỉ cho phép ADMIN truy cập
        if (!("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role))) {
            return "redirect:/access-denied";
        }

        // ✅ Nạp lại user từ DB (đảm bảo dữ liệu mới nhất)
        UserEntity user = userService.getUserById(currentUser.getUserID());
        if (user == null) {
            return "redirect:/access-denied";
        }

        // ✅ Đưa dữ liệu ra view
        model.addAttribute("role", role.toLowerCase());
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("user", user);
        model.addAttribute("currentNavbar", "profile");
        model.addAttribute("isProfileEdit", true);
        model.addAttribute("roles", new ArrayList<>()); // ✅ fix lỗi ở đây



        // ⚙️ Không cần danh sách roles vì đang edit profile cá nhân
        return "profile/profile-edit";
    }

    @PostMapping({"/admin/profile/edit", "/staff/profile/edit"})
    public String updateProfile(
            @ModelAttribute("user") UserEntity updatedUser,
            @RequestParam(required = false) String newPassword,
            BindingResult bindingResult,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttrs) {

        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        String role = (String) session.getAttribute("role");

        if (currentUser == null) return "redirect:/login";

        Long userIdToUpdate = currentUser.getUserID();

        if (bindingResult.hasErrors()) {
            System.out.println("hasErrors = " + bindingResult.hasErrors());
            bindingResult.getAllErrors().forEach(e -> System.out.println(e.toString()));
            model.addAttribute("role", role.toLowerCase());
            model.addAttribute("currentUser", currentUser);
            model.addAttribute("isProfileEdit", true); // Thêm flag để view phân biệt
            return "profile/profile-edit";
        }

        // ✅ Gọi service update
        userService.updateUser(userIdToUpdate, updatedUser, newPassword);

        return "redirect:/" + role.toLowerCase() + "/profile?success=Thông+tin+cá+nhân+đã+được+cập+nhật";
    }


}
