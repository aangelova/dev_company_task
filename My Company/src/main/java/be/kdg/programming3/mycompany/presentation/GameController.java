package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.domain.GameGenre;
import be.kdg.programming3.mycompany.domain.Platform;
import be.kdg.programming3.mycompany.presentation.session.SessionHistory;
import be.kdg.programming3.mycompany.presentation.viewmodels.GameViewModel;
import be.kdg.programming3.mycompany.service.GameService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class GameController {
    private final GameService gameService;
    private final SessionHistory sessionHistory;

    @Autowired
    public GameController(GameService gameService, SessionHistory sessionHistory) {
        this.gameService = gameService;
        this.sessionHistory = sessionHistory;
    }

    @GetMapping("/addgame")
    public String showAddGameForm(Model model) {
        sessionHistory.addPage("Add Game Form");
        model.addAttribute("game", new GameViewModel());
        model.addAttribute("allDevelopers", gameService.getAllDevelopers());
        model.addAttribute("allPlatforms", gameService.getAllPlatforms());
        return "games/addgame";
    }

    @PostMapping("/addgame")
    public String addGame(@ModelAttribute("game") @Valid GameViewModel gameViewModel,
                          BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            sessionHistory.addPage("Add Game Form - Validation Errors");
            model.addAttribute("allDevelopers", gameService.getAllDevelopers());
            return "games/addgame";
        }

        Game game = new Game();
        game.setName(gameViewModel.getName());
        game.setReleaseDate(gameViewModel.getReleaseDate());
        game.setPrice(gameViewModel.getPrice());

        try {
            game.setGenre(GameGenre.valueOf(gameViewModel.getGenre().toUpperCase()));
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("genre", "error.genre", "Invalid genre value provided");
            model.addAttribute("allDevelopers", gameService.getAllDevelopers());
            sessionHistory.addPage("Add Game Form - Invalid Genre");
            return "games/addgame";
        }

        game.setImageName(gameViewModel.getImageName());

        List<Developer> selectedDevelopers = gameService.getDevelopersByIds(gameViewModel.getDeveloperIds());
        for (Developer developer : selectedDevelopers) {
            game.getDevelopers().add(developer);
            developer.getGames().add(game);
        }

        List<Platform> selectedPlatforms = gameService.getPlatformsByIds(gameViewModel.getPlatformIds());
        for (Platform platform : selectedPlatforms) {
            game.getPlatforms().add(platform);
            platform.getGames().add(game);
        }


        gameService.addGame(game);
        sessionHistory.addPage("Game Added: " + game.getName());
        return "redirect:/games";
    }

    @GetMapping("/games")
    public String getAllGames(Model model) {
        sessionHistory.addPage("Games Page");
        model.addAttribute("games", gameService.getAllGames());
        return "games/games";
    }

    @GetMapping("/games/filter")
    public String filterGames(@RequestParam(required = false) String genre,
                              @RequestParam(required = false) Integer releaseYear,
                              @RequestParam(required = false) Double price,
                              Model model) {
        model.addAttribute("games", gameService.filterGames(genre, releaseYear, price));
        sessionHistory.addPage("Filtered Games");
        return "games/games";
    }

    @GetMapping("/games/{id}")
    public String getGameDetails(@PathVariable int id, Model model) {
        Game game = gameService.getGameById(id);
        List<Developer> developers = gameService.getDevelopersByGameId(id);
        game.setDevelopers(developers);
        model.addAttribute("game", game);
        model.addAttribute("developers", developers);
        model.addAttribute("platforms", game.getPlatforms());
        sessionHistory.addPage("Game Details Page");
        return "games/gamedetails";
    }

    @GetMapping("/games/delete/{id}")
    public String deleteGame(@PathVariable int id) {
        gameService.deleteGame(id);
        return "redirect:/games";
    }

    @GetMapping("/games/search")
    public String searchGames(@RequestParam("name") String name, Model model) {
        model.addAttribute("games", gameService.findGamesByName(name));
        return "games/games";
    }
}
