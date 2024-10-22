package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.service.GameService;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;




@Controller
public class GameController {
    private final GameService gameService;

    @Autowired
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/addgame")
    public String showAddGameForm(Model model) {
        model.addAttribute("game", new Game());
        return "addgame";
    }


    @PostMapping("/addgame")
    public String addGame(@ModelAttribute Game game) {
        System.out.println("Adding game: " + game); // Debug log
        if (game.getName() == null || game.getName().isEmpty()) {
            System.out.println("Error: Name is not being set correctly!");
        }
        if (game.getReleaseDate() == null) {
            System.out.println("Error: Release date is not being set correctly!");
        }
        if (game.getGenre() == null) {
            System.out.println("Error: Genre is not being set correctly!");
        }
        gameService.addGame(game);
        return "redirect:/games";
    }


    @GetMapping("/games")
    public String getAllGames(Model model) {
        List<Game> games = gameService.getAllGames();
        games.forEach(game -> System.out.println("Game: " + game.getName() + ", Image: " + game.getImageName()));
        model.addAttribute("games", games);
        return "games";
    }

    @GetMapping("/games/filter")
    public String filterGames(@RequestParam(required = false) String genre,
                              @RequestParam(required = false) Integer releaseYear,
                              @RequestParam(required = false) Double price,
                              Model model) {
        System.out.println("Filter criteria - Genre: " + genre + ", Year: " + releaseYear + ", Price: " + price);
        List<Game> filteredGames = gameService.filterGames(genre, releaseYear, price);
        model.addAttribute("games", filteredGames);
        return "games";
    }

    @Controller
    public class HomeController {
        @GetMapping("/")
        public String home() {
            return "redirect:/games";
        }


        @GetMapping("/games/{id}")
        public String getGameDetails(@PathVariable("id") int id, Model model) {
            Game game = gameService.getGameById(id);
            if (game == null) {
                return "redirect:/games";
            }
            model.addAttribute("game", game);
            return "gamedetails";
        }


    }
}
