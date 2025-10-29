package ass.webfruithsf302.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/home")
    public String home(HttpSession session) {
        if (session.getAttribute("username") == null) {
            session.setAttribute("username", "TestUser");
            //thêm dòng dưới nếu muốn test header chưa login hiện đang test headre dã login
            session.removeAttribute("username");
        }
        return "home"; // không cần .html
    }
}
