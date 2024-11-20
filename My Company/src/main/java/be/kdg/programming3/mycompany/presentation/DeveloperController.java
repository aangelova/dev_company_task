package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.presentation.session.SessionHistory;
import be.kdg.programming3.mycompany.presentation.viewmodels.DeveloperViewModel;
import be.kdg.programming3.mycompany.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;

//import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

@Controller
public class DeveloperController {
    private final DeveloperService developerService;
    private final SessionHistory sessionHistory;



    @Autowired
    public DeveloperController(DeveloperService developerService, SessionHistory sessionHistory) {
        this.developerService = developerService;
        this.sessionHistory = sessionHistory;
    }


    @GetMapping("/developers")
    public String getAllDevelopers(Model model) {
        sessionHistory.addPage("Developers Page");
        model.addAttribute("developers", developerService.getAllDevelopers());
        return "developers";
    }

    @GetMapping("/adddeveloper")
    public String addDeveloperForm(Model model) {
        sessionHistory.addPage("Add Developer Form");
        model.addAttribute("developer", new DeveloperViewModel());
        return "adddeveloper";
    }

    @PostMapping("/adddeveloper")
    public String addDeveloperSubmit(@ModelAttribute("developer") @Valid DeveloperViewModel developerViewModel,
                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            sessionHistory.addPage("Add Developer Form - Validation Errors");
            return "adddeveloper";
        }

        Developer developer = new Developer();
        developer.setName(developerViewModel.getName());
        developer.setFoundedYear(developerViewModel.getFoundedYear());
        developer.setCountry(developerViewModel.getCountry());
        developer.setImageName(developerViewModel.getImageName());

        developerService.addDeveloper(developer);
        sessionHistory.addPage("Developer Added: " + developer.getName());
        return "redirect:/developers";
    }


}
