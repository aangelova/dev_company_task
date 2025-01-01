package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.presentation.session.SessionHistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SessionHistoryController {

    private final SessionHistory sessionHistory;

    @Autowired
    public SessionHistoryController(SessionHistory sessionHistory) {
        this.sessionHistory = sessionHistory;
    }

    @GetMapping("/sessionhistory")
    public String getSessionHistory(Model model) {
        model.addAttribute("pageHistory", sessionHistory.getPageHistory());
        return "log/sessionhistory";
    }

}
