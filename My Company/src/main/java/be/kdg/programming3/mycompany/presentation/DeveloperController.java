package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.presentation.session.SessionHistory;
import be.kdg.programming3.mycompany.presentation.viewmodels.DeveloperViewModel;
import be.kdg.programming3.mycompany.repository.GameDeveloperRepository;
import be.kdg.programming3.mycompany.repository.SpringData.GameRepository;
import be.kdg.programming3.mycompany.service.DeveloperService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class DeveloperController {
    private final DeveloperService developerService;
    private final SessionHistory sessionHistory;
    private final GameDeveloperRepository gameDeveloperRepository;
    private final GameRepository gameRepository;

    @Autowired
    public DeveloperController(
            DeveloperService developerService,
            SessionHistory sessionHistory,
            GameDeveloperRepository gameDeveloperRepository,
            GameRepository gameRepository
    ) {
        this.developerService = developerService;
        this.sessionHistory = sessionHistory;
        this.gameDeveloperRepository = gameDeveloperRepository;
        this.gameRepository = gameRepository;
    }

    @GetMapping("/developers")
    public String getAllDevelopers(Model model) {
        sessionHistory.addPage("Developers Page");
        model.addAttribute("developers", developerService.getAllDevelopers());
        return "devs/developers";
    }

    @GetMapping("/adddeveloper")
    public String addDeveloperForm(Model model) {
        sessionHistory.addPage("Add Developer Form");
        model.addAttribute("developer", new DeveloperViewModel());
        model.addAttribute("allGames", gameRepository.findAll());
        return "devs/adddeveloper";
    }

    @PostMapping("/adddeveloper")
    public String addDeveloperSubmit(@ModelAttribute("developer") @Valid DeveloperViewModel developerViewModel,
                                     BindingResult bindingResult,
                                     Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("allGames", gameRepository.findAll());
            sessionHistory.addPage("Add Developer Form - Validation Errors");
            return "devs/adddeveloper";
        }

        Developer developer = new Developer();
        developer.setName(developerViewModel.getName());
        developer.setFoundedYear(developerViewModel.getFoundedYear());
        developer.setCountry(developerViewModel.getCountry());
        developer.setImageName(developerViewModel.getImageName());

        List<Game> selectedGames = gameRepository.findAllById(developerViewModel.getGameIds());

        for (Game game : selectedGames) {
            developer.addGame(game);
        }

        developerService.addDeveloper(developer);
        sessionHistory.addPage("Developer Added: " + developer.getName());
        return "redirect:/developers";
    }


    @GetMapping("/developers/{id}")
    public String getDeveloperDetails(@PathVariable int id, Model model) {
        Developer developer = developerService.getDeveloperById(id);

        List<Game> games = developer.getGames();


        sessionHistory.addPage("Developer Details Page");
        model.addAttribute("developer", developer);
        model.addAttribute("games", games);
        return "devs/developerdetails";
    }

    @GetMapping("/developers/delete/{id}")
    public String deleteDeveloper(@PathVariable int id) {
        developerService.deleteDeveloper(id);
        return "redirect:/developers";
    }

    @GetMapping("/developers/search")
    public String searchDevelopers(@RequestParam("country") String country, Model model) {
        List<Developer> developers = developerService.searchDevelopersByCountry(country);
        model.addAttribute("developers", developers);
        return "devs/developers";
    }
}
