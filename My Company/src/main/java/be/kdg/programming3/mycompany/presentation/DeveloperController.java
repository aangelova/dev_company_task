package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class DeveloperController {

    @Autowired
    private DeveloperService developerService;


    @Autowired
    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
        System.out.println("DeveloperController instantiated");
    }


    // Display all developers
    @GetMapping("/developers")
    public String getAllDevelopers(Model model) {
        model.addAttribute("developers", developerService.getAllDevelopers());
        return "developers";
    }

    // Add new developer form
    @GetMapping("/adddeveloper")
    public String addDeveloperForm(Model model) {
        model.addAttribute("developer", new Developer());
        return "adddeveloper";
    }



//    @PostMapping("/adddeveloper")
//    public String addDeveloperSubmit(@ModelAttribute Developer developer) {
//        developerService.addDeveloper(developer);
//        return "redirect:/developers";
//    }

    @PostMapping("/adddeveloper")
    public String addDeveloperSubmit(@ModelAttribute Developer developer) {
        System.out.println("Adding developer: " + developer);
        developerService.addDeveloper(developer);
        return "redirect:/developers";
    }
}
