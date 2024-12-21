package be.kdg.programming3.mycompany.presentation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index"; // Refers to index.html in src/main/resources/templates
    }
}
