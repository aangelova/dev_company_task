package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.domain.GameGenre;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Scanner;

@Component
public class View {
    private final Scanner scanner = new Scanner(System.in);

    public int showMenu() {
        System.out.println("What would you like to do?");
        System.out.println("1) Show all games");
        System.out.println("2) Add a game");
        System.out.println("3) Show a game from genre");
        System.out.println("4) Show all developers");
        System.out.println("0) Quit");
        System.out.print("Your choice: ");
        return scanner.nextInt();
    }

    public String getGameName() {
        System.out.print("Enter game name: ");
        scanner.nextLine();
        return scanner.nextLine();
    }

    public LocalDate getGameReleaseDate() {
        System.out.print("Enter game release date (yyyy-mm-dd): ");
        String dateInput = scanner.nextLine();
        return LocalDate.parse(dateInput);
    }

    public double getGamePrice() {
        System.out.print("Enter game price: ");
        return scanner.nextDouble();
    }

    public GameGenre getGameGenre() {
        System.out.println("Choose a genre: 1=ACTION, 2=ADVENTURE, 3=RPG, 4=STRATEGY, 5=SIMULATION, 6=SPORTS");
        int genreChoice = scanner.nextInt();
        return GameGenre.values()[genreChoice - 1];
    }

    public void showAllGames(String games) {
        System.out.println("Available Games:");
        System.out.println(games);
    }

    public void showAllDevelopers(String developers) {
        System.out.println("Available Developers:");
        System.out.println(developers);
    }

    public void showSuccessMessage(String message) {
        System.out.println(message);
    }

    public void showErrorMessage(String message) {
        System.out.println("Error: " + message);
    }
}
