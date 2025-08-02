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
public class GameController {
    private static final Logger logger = LoggerFactory.getLogger(GameController.class);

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
        logger.info("Displaying Add Game Form");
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
            logger.warn("Validation errors while adding game: {}", bindingResult.getAllErrors());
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
            logger.error("Invalid genre value: {}", gameViewModel.getGenre(), e);
            bindingResult.rejectValue("genre", "error.genre", "Invalid genre value provided");
            model.addAttribute("allDevelopers", developerRepository.findAll());
            sessionHistory.addPage("Add Game Form - Invalid Genre");
            return "games/addgame";
        }

        game.setImageName(gameViewModel.getImageName());

        List<Developer> selectedDevelopers = developerRepository.findAllById(gameViewModel.getDeveloperIds());
        logger.info("Selected developer IDs: {}", gameViewModel.getDeveloperIds());

        for (Developer developer : selectedDevelopers) {
            logger.debug("Adding developer '{}' to game '{}'", developer.getName(), game.getName());
            game.getDevelopers().add(developer);
            developer.getGames().add(game);
        }

        logger.info("Saving new game: {}", game.getName());
        gameService.addGame(game);
        sessionHistory.addPage("Game Added: " + game.getName());

        return "redirect:/games";
    }

    @GetMapping("/games")
    public String getAllGames(Model model) {
        sessionHistory.addPage("Games Page");
        List<Game> games = gameService.getAllGames();
        games.forEach(game -> logger.debug("Game: {}, Image: {}", game.getName(), game.getImageName()));
        model.addAttribute("games", games);
        return "games/games";
    }

    @GetMapping("/games/filter")
    public String filterGames(@RequestParam(required = false) String genre,
                              @RequestParam(required = false) Integer releaseYear,
                              @RequestParam(required = false) Double price,
                              Model model) {
        logger.info("Filtering games - Genre: {}, Year: {}, Price: {}", genre, releaseYear, price);
        List<Game> filteredGames = gameService.filterGames(genre, releaseYear, price);
        sessionHistory.addPage("Filtered Games");
        model.addAttribute("games", filteredGames);
        return "games/games";
    }

    @GetMapping("/games/{id}")
    public String getGameDetails(@PathVariable int id, Model model) {
        Game game = gameService.getGameById(id);
        logger.info("Loading game details for game ID {}", id);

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
        logger.warn("Deleting game with ID {}", id);
        gameService.deleteGame(id);
        return "redirect:/games";
    }

    @GetMapping("/games/search")
    public String searchGames(@RequestParam("name") String name, Model model) {
        logger.info("Searching games with name containing '{}'", name);
        List<Game> games = gameService.findGamesByName(name);
        model.addAttribute("games", games);
        return "games/games";
    }
}
