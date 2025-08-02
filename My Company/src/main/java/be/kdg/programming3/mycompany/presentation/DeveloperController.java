package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.presentation.session.SessionHistory;
import be.kdg.programming3.mycompany.presentation.viewmodels.DeveloperViewModel;
import be.kdg.programming3.mycompany.repository.GameDeveloperRepository;
import be.kdg.programming3.mycompany.repository.SpringData.GameRepository;
import be.kdg.programming3.mycompany.service.DeveloperService;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class DeveloperController {
    private static final Logger logger = LoggerFactory.getLogger(DeveloperController.class);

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
        logger.info("Loading all developers...");
        sessionHistory.addPage("Developers Page");
        model.addAttribute("developers", developerService.getAllDevelopers());
        return "devs/developers";
    }

    @GetMapping("/adddeveloper")
    public String addDeveloperForm(Model model) {
        logger.info("Opening developer form...");
        sessionHistory.addPage("Add Developer Form");
        model.addAttribute("developer", new DeveloperViewModel());
        model.addAttribute("allGames", gameRepository.findAll());
        return "devs/adddeveloper";
    }

    @PostMapping("/adddeveloper")
    public String addDeveloperSubmit(@ModelAttribute("developer") @Valid DeveloperViewModel developerViewModel,
                                     BindingResult bindingResult,
                                     Model model) {
        logger.info("Submitting new developer: {}", developerViewModel.getName());

        if (bindingResult.hasErrors()) {
            logger.warn("Validation failed for developer form: {}", bindingResult.getAllErrors());
            model.addAttribute("allGames", gameRepository.findAll());
            sessionHistory.addPage("Add Developer Form - Validation Errors");
            return "devs/adddeveloper";
        }

        Developer developer = new Developer();
        developer.setName(developerViewModel.getName());
        developer.setFoundedYear(developerViewModel.getFoundedYear());
        developer.setCountry(developerViewModel.getCountry());
        developer.setImageName(developerViewModel.getImageName());

        List<Integer> gameIds = developerViewModel.getGameIds();
        logger.info("Selected game IDs: {}", gameIds);

        List<Game> selectedGames = gameRepository.findAllById(gameIds);
        logger.info("Fetched {} games from database", selectedGames.size());

        for (Game game : selectedGames) {
            logger.debug("Adding game '{}' to developer '{}'", game.getName(), developer.getName());
            developer.addGame(game);
        }

        developerService.addDeveloper(developer);
        logger.info("Successfully added developer: {}", developer.getName());

        sessionHistory.addPage("Developer Added: " + developer.getName());
        return "redirect:/developers";
    }

    @GetMapping("/developers/{id}")
    public String getDeveloperDetails(@PathVariable int id, Model model) {
        logger.info("Loading details for developer ID: {}", id);

        Developer developer = developerService.getDeveloperById(id);
        List<Game> games = developer.getGames();

        logger.info("Developer '{}' is associated with {} games", developer.getName(), games.size());

        sessionHistory.addPage("Developer Details Page");
        model.addAttribute("developer", developer);
        model.addAttribute("games", games);
        return "devs/developerdetails";
    }

    @GetMapping("/developers/delete/{id}")
    public String deleteDeveloper(@PathVariable int id) {
        logger.warn("Deleting developer with ID: {}", id);
        developerService.deleteDeveloper(id);
        return "redirect:/developers";
    }

    @GetMapping("/developers/search")
    public String searchDevelopers(@RequestParam("country") String country, Model model) {
        logger.info("Searching developers by country: {}", country);
        List<Developer> developers = developerService.searchDevelopersByCountry(country);
        model.addAttribute("developers", developers);
        return "devs/developers";
    }
}
