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
            redirectAttributes.addAttribute("phone", phone); // Giữ lại số điện thoại
            return "redirect:/login?error";
        }
        session.setAttribute("user", user);
        return "redirect:/home";
    }

    @PostMapping("/register")
    public String registerPost(@RequestParam String fullName,
                               @RequestParam String phone,
                               @RequestParam String password,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        try {
            UserEntity newUser = userService.register(fullName, phone, password);
            session.setAttribute("user", newUser);
            return "redirect:/home";
        } catch (RuntimeException e) {
            // Giữ lại tất cả thông tin đã nhập
            redirectAttributes.addAttribute("fullName", fullName);
            redirectAttributes.addAttribute("phone", phone);
            redirectAttributes.addAttribute("error", e.getMessage());
            return "redirect:/register";
        }
    }

    @PostMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }
}
