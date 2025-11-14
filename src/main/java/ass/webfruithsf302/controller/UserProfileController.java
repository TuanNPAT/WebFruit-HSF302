package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.CategoryEntity;
import ass.webfruithsf302.entity.OrderEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.service.CategoryService;
import ass.webfruithsf302.service.OrderService;
import ass.webfruithsf302.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/profile")
@Slf4j
public class UserProfileController {

    @Autowired
    private UserService userService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private OrderService orderService;

    @ModelAttribute("categories")
    public List<CategoryEntity> getCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping
    public String showProfile(HttpSession session, Model model) {
        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        if (currentUser == null) {
            return "redirect:/login";
        }

        // Lấy thông tin user mới nhất từ database
        UserEntity user = userService.getUserById(currentUser.getUserID());
        model.addAttribute("user", user);

        // Lấy 5 đơn hàng gần đây
        List<OrderEntity> recentOrders = orderService.getRecentOrdersByUser(user, 5);
        model.addAttribute("recentOrders", recentOrders);

        return "profile/profile";
    }

    @GetMapping("/edit")
    public String showEditProfile(HttpSession session, Model model) {
        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        if (currentUser == null) {
            return "redirect:/login";
        }

        UserEntity user = userService.getUserById(currentUser.getUserID());
        model.addAttribute("user", user);
        return "profile/edit";
    }

    @PostMapping("/edit")
    public String updateProfile(@ModelAttribute UserEntity updatedUser,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        try {
            UserEntity currentUser = (UserEntity) session.getAttribute("user");
            if (currentUser == null) {
                return "redirect:/login";
            }

            // Lấy user hiện tại và cập nhật thông tin
            UserEntity existingUser = userService.getUserById(currentUser.getUserID());
            if (existingUser != null) {
                existingUser.setFullName(updatedUser.getFullName());
                existingUser.setEmail(updatedUser.getEmail());
                existingUser.setPhone(updatedUser.getPhone());
                existingUser.setAddress(updatedUser.getAddress());

                userService.updateUser(currentUser.getUserID(), existingUser, null);
                // Cập nhật session với thông tin mới
                session.setAttribute("user", existingUser);
                redirectAttributes.addFlashAttribute("successMessage", "Cập nhật thông tin thành công!");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra khi cập nhật thông tin!");
            }
        } catch (Exception e) {
            log.error("Error updating profile: ", e);
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra: " + e.getMessage());
        }

        return "redirect:/profile";
    }

    @GetMapping("/change-password")
    public String showChangePassword(HttpSession session, Model model) {
        UserEntity currentUser = (UserEntity) session.getAttribute("user");
        if (currentUser == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", currentUser);
        return "profile/change-password";
    }

    @PostMapping("/change-password")
    public String changePassword(@RequestParam String oldPassword,
                                @RequestParam String newPassword,
                                @RequestParam String confirmPassword,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        try {
            UserEntity currentUser = (UserEntity) session.getAttribute("user");
            if (currentUser == null) {
                return "redirect:/login";
            }

            // Kiểm tra password mới và xác nhận có khớp không
            if (!newPassword.equals(confirmPassword)) {
                redirectAttributes.addFlashAttribute("errorMessage", "Mật khẩu mới và xác nhận mật khẩu không khớp!");
                return "redirect:/profile/change-password";
            }

            // Thay đổi mật khẩu
            UserEntity user = userService.getUserById(currentUser.getUserID());
            if (user != null && user.getPassword().equals(oldPassword)) {
                user.setPassword(newPassword);
                userService.updateUser(currentUser.getUserID(), user, newPassword);
                // Cập nhật session
                session.setAttribute("user", user);
                redirectAttributes.addFlashAttribute("successMessage", "Đổi mật khẩu thành công!");
                return "redirect:/profile";
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "Mật khẩu cũ không đúng!");
                return "redirect:/profile/change-password";
            }
        } catch (Exception e) {
            log.error("Error changing password: ", e);
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra: " + e.getMessage());
            return "redirect:/profile/change-password";
        }
    }
}
