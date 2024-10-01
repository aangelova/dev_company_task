package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.GameGenre;
import be.kdg.programming3.mycompany.service.GameService;
import be.kdg.programming3.mycompany.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class Presenter {
    private final View view;
    private final GameService gameService;
    private final DeveloperService developerService;

    @Autowired
    public Presenter(View view, GameService gameService, DeveloperService developerService) {
        this.view = view;
        this.gameService = gameService;
        this.developerService = developerService;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int choice = view.showMenu();
            switch (choice) {
                case 1:
                    showAllGames();
                    break;
                case 2:
                    addGame();
                    break;
                case 3:
                    showGamesByGenre();
                    break;
                case 4:
                    showAllDevelopers();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    view.showErrorMessage("Invalid choice! Please choose again.");
                    break;
            }
        }
    }

    private void showAllGames() {
        List<Game> games = gameService.getAllGames();
        if (games.isEmpty()) {
            view.showErrorMessage("No games available.");
        } else {
            StringBuilder gamesList = new StringBuilder();
            for (Game game : games) {
                gamesList.append(game.toString()).append("\n");
            }
            view.showAllGames(gamesList.toString());
        }
    }

    private void addGame() {
        String gameName = view.getGameName();
        LocalDate releaseDate = view.getGameReleaseDate();
        double price = view.getGamePrice();
        GameGenre genre = view.getGameGenre();

        Game newGame = new Game(gameName, releaseDate, price, genre);
        gameService.addGame(newGame);
        view.showSuccessMessage("Game '" + gameName + "' added successfully!");
    }

    private void showGamesByGenre() {
        GameGenre genre = view.getGameGenre();
        List<Game> games = gameService.getAllGames();

        StringBuilder gamesList = new StringBuilder();
        for (Game game : games) {
            if (game.getGenre() == genre) {
                gamesList.append(game.toString()).append("\n");
            }
        }

        if (gamesList.length() == 0) {
            view.showErrorMessage("No games available in this genre.");
        } else {
            view.showAllGames(gamesList.toString());
        }
    }

    private void showAllDevelopers() {
        List<Developer> developers = developerService.getAllDevelopers();
        if (developers.isEmpty()) {
            view.showErrorMessage("No developers available.");
        } else {
            StringBuilder developerList = new StringBuilder();
            for (Developer developer : developers) {
                developerList.append(developer.toString()).append("\n");
            }
            view.showAllDevelopers(developerList.toString());
        }
    }
}

