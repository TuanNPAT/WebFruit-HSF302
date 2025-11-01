package com.fruitshop.controller;

import com.fruitshop.dto.LoginRequest;
import com.fruitshop.dto.RegisterRequest;
import com.fruitshop.model.User;
import com.fruitshop.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.regex.Pattern;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService s) { this.userService = s; }

    private final Pattern phonePattern = Pattern.compile("^0\\d{9}$");
    private final Pattern gmailPattern = Pattern.compile("^[\\w.+\\-]+@(gmail\\.com|fpt\\.edu\\.vn)$");
    private final Pattern usernamePattern = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]+$");
    private final Pattern passwordPattern = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[^A-Za-z\\d]).{6,}$");

    @GetMapping({"/", "/login"})
    public String loginForm(Model model) {
        model.addAttribute("login", new LoginRequest());
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@ModelAttribute LoginRequest login,
                          Model model,
                          HttpSession session) {

        String username = login.getUsername() == null ? "" : login.getUsername().trim();
        String password = login.getPassword() == null ? "" : login.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            model.addAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
            return "login";
        }

        boolean okFormat = phonePattern.matcher(username).matches() || gmailPattern.matcher(username).matches();
        if (!okFormat) {
            model.addAttribute("error", "Số điện thoại phải 10 số bắt đầu bằng 0 hoặc email phải là @gmail.com hoặc @fpt.edu.vn");
            return "login";
        }

        boolean success = userService.checkLogin(username, password);
        if (!success) {
            model.addAttribute("error", "Tài khoản hoặc mật khẩu không đúng!");
            return "login";
        }

        Optional<User> user = userService.findByUsername(username);
        session.setAttribute("USER", user.get());
        return "redirect:/home";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("register", new RegisterRequest());
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@ModelAttribute RegisterRequest req, Model model) {
        String fullname = req.getFullname() == null ? "" : req.getFullname().trim();
        String username = req.getUsername() == null ? "" : req.getUsername().trim();
        String password = req.getPassword() == null ? "" : req.getPassword();
        String confirm = req.getConfirmPassword() == null ? "" : req.getConfirmPassword();

        if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            model.addAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
            return "register";
        }

        boolean isPhone = phonePattern.matcher(username).matches();
        boolean isEmail = gmailPattern.matcher(username).matches();

        if (!isPhone && !isEmail) {
            model.addAttribute("error", "Username phải là SĐT (10 số bắt đầu 0) hoặc Email (@gmail.com hoặc @fpt.edu.vn).");
            return "register";
        }

        if (!isPhone) {
            String local = username.split("@")[0];
            if (!usernamePattern.matcher(local).matches()) {
                model.addAttribute("error", "Tên đăng nhập (phần trước @) phải chứa chữ và số nếu bạn dùng email.");
                return "register";
            }
        }

        if (!passwordPattern.matcher(password).matches()) {
            model.addAttribute("error", "Mật khẩu tối thiểu 6 ký tự, gồm chữ, số và ít nhất 1 ký tự đặc biệt.");
            return "register";
        }

        if (!password.equals(confirm)) {
            model.addAttribute("error", "Mật khẩu và xác nhận mật khẩu không trùng khớp.");
            return "register";
        }

        if (userService.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Tài khoản đã tồn tại.");
            return "register";
        }

        User u = new User();
        u.setFullname(fullname);
        u.setUsername(username);
        u.setPassword(password);
        if (isPhone) u.setPhone(username);
        else u.setEmail(username);

        userService.register(u);
        model.addAttribute("success", "Đăng ký thành công! Bạn có thể đăng nhập.");
        return "register";
    }

    @GetMapping("/home")
    public String homePage(Model model, HttpSession session) {
        Object obj = session.getAttribute("USER");
        if (obj == null) return "redirect:/login";
        User u = (User) obj;
        model.addAttribute("fullname", u.getFullname() == null ? u.getUsername() : u.getFullname());
        return "home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
