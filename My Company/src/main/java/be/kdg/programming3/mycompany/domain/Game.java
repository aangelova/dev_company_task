package be.kdg.programming3.mycompany.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Game {
    private String name;
    private LocalDate releaseDate;
    private double price;
    private GameGenre genre;
    private List<Developer> developers;  // List to hold associated developers

    public Game() {
        this.developers = new ArrayList<>();
    }

    public Game(String name, LocalDate releaseDate, double price, GameGenre genre) {
        this.name = name;
        this.releaseDate = releaseDate;
        this.price = price;
        this.genre = genre;
        this.developers = new ArrayList<>();
    }

    public void addDeveloper(Developer developer) {
        developers.add(developer);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public double getPrice() {
        return price;
    }

    public GameGenre getGenre() {
        return genre;
    }

    public List<Developer> getDevelopers() {
        return developers;
    }

    @Override
    public String toString() {
        return String.format("Game{name='%s', releaseDate=%s, price=%.2f, genre=%s, developers=%s}",
                name, releaseDate, price, genre, developers);
    }
}
