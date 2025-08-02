package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.domain.GameGenre;
import be.kdg.programming3.mycompany.domain.Platform;
import be.kdg.programming3.mycompany.presentation.session.SessionHistory;
import be.kdg.programming3.mycompany.presentation.viewmodels.GameViewModel;
import be.kdg.programming3.mycompany.repository.GameDeveloperRepository;
import be.kdg.programming3.mycompany.repository.SpringData.DeveloperRepository;
import be.kdg.programming3.mycompany.service.GameService;

import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@Controller
public class GameController {
    private final GameService gameService;
    private final SessionHistory sessionHistory;
    private final GameDeveloperRepository gameDeveloperRepository;
    private final DeveloperRepository developerRepository;

    @Autowired
    public GameController(GameService gameService,
                          SessionHistory sessionHistory,
                          GameDeveloperRepository gameDeveloperRepository,
                          DeveloperRepository developerRepository) {
        this.gameService = gameService;
        this.sessionHistory = sessionHistory;
        this.gameDeveloperRepository = gameDeveloperRepository;
        this.developerRepository = developerRepository;
    }

    @GetMapping("/addgame")
    public String showAddGameForm(Model model) {
        sessionHistory.addPage("Add Game Form");
        model.addAttribute("game", new GameViewModel());
        model.addAttribute("allDevelopers", developerRepository.findAll());
        return "games/addgame";
    }

    @PostMapping("/addgame")
    public String addGame(@ModelAttribute("game") @Valid GameViewModel gameViewModel,
                          BindingResult bindingResult,
                          Model model) {

        if (bindingResult.hasErrors()) {
            System.out.println("Validation errors found: " + bindingResult.getAllErrors());
            model.addAttribute("allDevelopers", developerRepository.findAll());
            sessionHistory.addPage("Add Game Form - Validation Errors");
            return "games/addgame";
        }

        Game game = new Game();
        game.setName(gameViewModel.getName());
        game.setReleaseDate(gameViewModel.getReleaseDate());
        game.setPrice(gameViewModel.getPrice());

        try {
            GameGenre genre = GameGenre.valueOf(gameViewModel.getGenre().toUpperCase());
            game.setGenre(genre);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid genre value provided");
            bindingResult.rejectValue("genre", "error.genre", "Invalid genre value provided");
            model.addAttribute("allDevelopers", developerRepository.findAll());
            sessionHistory.addPage("Add Game Form - Invalid Genre");
            return "games/addgame";
        }

        game.setImageName(gameViewModel.getImageName());

        List<Developer> selectedDevelopers = developerRepository.findAllById(gameViewModel.getDeveloperIds());

        for (Developer developer : selectedDevelopers) {
            game.getDevelopers().add(developer);
            developer.getGames().add(game);
        }


        System.out.println("Adding game: " + game);
        gameService.addGame(game);
        sessionHistory.addPage("Game Added: " + game.getName());

        return "redirect:/games";
    }

    @GetMapping("/games")
    public String getAllGames(Model model) {
        sessionHistory.addPage("Games Page");
        List<Game> games = gameService.getAllGames();
        games.forEach(game -> System.out.println("Game: " + game.getName() + ", Image: " + game.getImageName()));
        model.addAttribute("games", games);
        return "games/games";
    }

    @GetMapping("/games/filter")
    public String filterGames(@RequestParam(required = false) String genre,
                              @RequestParam(required = false) Integer releaseYear,
                              @RequestParam(required = false) Double price,
                              Model model) {
        System.out.println("Filter criteria - Genre: " + genre + ", Year: " + releaseYear + ", Price: " + price);
        List<Game> filteredGames = gameService.filterGames(genre, releaseYear, price);
        sessionHistory.addPage("Filtered Games");
        model.addAttribute("games", filteredGames);
        return "games/games";
    }

    @GetMapping("/games/{id}")
    public String getGameDetails(@PathVariable int id, Model model) {
        Game game = gameService.getGameById(id);
        List<Developer> developers = gameDeveloperRepository.getDevelopersByGameId(id);
        game.setDevelopers(developers);
        List<Platform> platforms = game.getPlatforms();
        sessionHistory.addPage("Game Details Page");
        model.addAttribute("game", game);
        model.addAttribute("developers", developers);
        model.addAttribute("platforms", platforms);
        return "games/gamedetails";
    }

    @GetMapping("/games/delete/{id}")
    public String deleteGame(@PathVariable int id) {
        gameService.deleteGame(id);
        return "redirect:/games";
    }

    @GetMapping("/games/search")
    public String searchGames(@RequestParam("name") String name, Model model) {
        List<Game> games = gameService.findGamesByName(name);
        model.addAttribute("games", games);
        return "games/games";
    }
}
