package be.kdg.programming3.mycompany.presentation.console;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.domain.GameGenre; // Import GameGenre
import be.kdg.programming3.mycompany.service.DeveloperService;
import be.kdg.programming3.mycompany.service.GameService;

import java.time.LocalDate;
import java.util.Scanner;

public class View {
    private final DeveloperService developerService;
    private final GameService gameService;

    public View(DeveloperService developerService, GameService gameService) {
        this.developerService = developerService;
        this.gameService = gameService;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("1. Add new Game");
            System.out.println("2. Add new Developer");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addNewGame(scanner);
                    break;
                case 2:
                    addNewDeveloper(scanner);
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        System.out.println("Exiting console application...");
    }

    private void addNewGame(Scanner scanner) {
        System.out.print("Enter game name: ");
        String name = scanner.nextLine();

        System.out.print("Enter release year: ");
        int year = scanner.nextInt();

        System.out.print("Enter release month: ");
        int month = scanner.nextInt();

        System.out.print("Enter release day: ");
        int day = scanner.nextInt();
        scanner.nextLine();  // Consume the leftover newline character

        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter genre (ACTION, RPG, ADVENTURE, SIMULATION, SPORTS): ");
        String genreString = scanner.nextLine();
        GameGenre genre = GameGenre.valueOf(genreString.toUpperCase());

        System.out.print("Enter image name (with extension, e.g., 'game_image.jpg'): ");
        String imageName = scanner.nextLine();

        Game game = new Game(name, LocalDate.of(year, month, day), price, genre, imageName);
        gameService.addGame(game);

        System.out.println("Game added: " + game);
    }

    private void addNewDeveloper(Scanner scanner) {
        System.out.print("Enter developer name: ");
        String name = scanner.nextLine();

        System.out.print("Enter founded year: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter country: ");
        String country = scanner.nextLine();

        System.out.print("Enter image name (with extension, e.g., 'developer_image.jpg'): ");
        String imageName = scanner.nextLine();

        Developer developer = new Developer(name, year, country, imageName);
        developerService.addDeveloper(developer);

        System.out.println("Developer added: " + developer);
    }
}
