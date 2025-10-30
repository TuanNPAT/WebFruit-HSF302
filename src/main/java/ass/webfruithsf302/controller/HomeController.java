package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.CategoryEntity;
import ass.webfruithsf302.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    CategoryService categoryService;

    @ModelAttribute("categories")
    public List<CategoryEntity> getCategories() {
        return categoryService.getAllCategories();
    }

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
