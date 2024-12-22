package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.presentation.session.SessionHistory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final SessionHistory sessionHistory;

    public HomeController(SessionHistory sessionHistory) {
        this.sessionHistory = sessionHistory;
    }


    @GetMapping("/")
    public String index() {
        sessionHistory.addPage("Home Page");
        return "index"; // Refers to index.html in src/main/resources/templates
    }
}
