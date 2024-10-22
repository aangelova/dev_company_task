package be.kdg.programming3.mycompany.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Game {
<<<<<<< HEAD
=======

    private static int idCounter = 1; // To auto-increment ID

    private int id;
>>>>>>> 2b72c40 (week 5)
    private String name;
    private LocalDate releaseDate;
    private double price;
    private GameGenre genre;
<<<<<<< HEAD
    private List<Developer> developers;  // List to hold associated developers
=======
    private List<Developer> developers;
    private String imageName;

>>>>>>> 2b72c40 (week 5)

    public Game() {
        this.developers = new ArrayList<>();
    }

<<<<<<< HEAD
    public Game(String name, LocalDate releaseDate, double price, GameGenre genre) {
=======
    public Game(String name, LocalDate releaseDate, double price, GameGenre genre, String imageName) {
        this.id = idCounter++;
>>>>>>> 2b72c40 (week 5)
        this.name = name;
        this.releaseDate = releaseDate;
        this.price = price;
        this.genre = genre;
<<<<<<< HEAD
        this.developers = new ArrayList<>();
    }

=======
        this.imageName = imageName;
        this.developers = new ArrayList<>();
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }
>>>>>>> 2b72c40 (week 5)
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
<<<<<<< HEAD
=======


    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setGenre(GameGenre genre) {
        this.genre = genre;
    }

>>>>>>> 2b72c40 (week 5)
}
