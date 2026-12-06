package hutech.j2ee.bai6.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }

    @GetMapping("/order")
    public String orderPage(Authentication authentication, Model model) {
        model.addAttribute("username", authentication.getName());
        return "order";
    }

    @GetMapping("/403")
    public String accessDenied(Authentication authentication, Model model) {
        if (authentication != null) {
            model.addAttribute("username", authentication.getName());
            model.addAttribute("roles", authentication.getAuthorities());
        }
        return "403";
    }
}
