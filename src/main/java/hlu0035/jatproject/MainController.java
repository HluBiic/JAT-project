package hlu0035.jatproject;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    
    
    // Optional: login page if you want a custom login form
    @GetMapping("/login")
    public String login() {
        return "login"; // maps to src/main/resources/templates/login.html
    }
    
    @GetMapping("/home")
    public String home() {
        return "home"; // Spring looks for home.html in templates/home.html
    }
    
    @GetMapping("/favourites")
    public String favourites() {
        return "favourites"; // Spring looks for favourites.html in templates/favourites.html
    }
    
    @GetMapping("/edit")
    public String edit() {
        return "edit"; // Spring looks for edit.html in templates/edit.html
    }
}
