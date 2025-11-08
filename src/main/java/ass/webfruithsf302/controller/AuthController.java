package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {
    @Autowired private UserService userService;

    // Method chung để redirect theo role
    private String redirectByRole(UserEntity user) {
        String roleName = user.getRole().getRoleName();
        if ("ADMIN".equalsIgnoreCase(roleName)) {
            return "redirect:/admin/dashboard";
        } else if ("STAFF".equalsIgnoreCase(roleName)) {
            return "redirect:/staff/dashboard";
        } else {
            return "redirect:/home";
        }
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String register() {
        return "auth/register";
    }


    @PostMapping("/login")
    public String loginPost(@RequestParam String phone,
                            @RequestParam String password,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {

        UserEntity user = userService.getUserByPhoneAndPassword(phone, password);
        if (user == null) {
            redirectAttributes.addAttribute("phone", phone);
            redirectAttributes.addFlashAttribute("error", "Sai số điện thoại hoặc mật khẩu!");
            return "redirect:/login";
        }

        // Lưu user và role vào session
        session.setAttribute("userId", user.getUserID());
        session.setAttribute("user", user);
        session.setAttribute("role", user.getRole().getRoleName());

        // Dùng method chung
        return redirectByRole(user);
    }

    @PostMapping("/register")
    public String registerPost(@RequestParam String fullName,
                               @RequestParam String phone,
                               @RequestParam String password,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        try {
            UserEntity newUser = userService.register(fullName, phone, password);

            // Lưu user và role vào session
            session.setAttribute("user", newUser);
            session.setAttribute("role", newUser.getRole().getRoleName());

            // Dùng method chung
            return redirectByRole(newUser);

        } catch (RuntimeException e) {
            // Giữ lại thông tin đã nhập
            redirectAttributes.addFlashAttribute("fullName", fullName);
            redirectAttributes.addFlashAttribute("phone", phone);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/register";
        }
    }


    @PostMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/")
    public String backHome() {
        return "redirect:/home";
    }

}


