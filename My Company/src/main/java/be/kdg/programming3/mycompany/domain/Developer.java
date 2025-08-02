package be.kdg.programming3.mycompany.domain;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Entity
@Table(name = "developer")
public class Developer {

    private static final Logger logger = LoggerFactory.getLogger(Developer.class);


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "founded_year", nullable = false)
    private int foundedYear;

    @Column(name = "country", nullable = false, length = 50)
    private String country;

    @Column(name = "image_name", length = 100)
    private String imageName;

    @ManyToMany(mappedBy = "developers", cascade = {
            CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH
    })
    private List<Game> games = new ArrayList<>();


    public Developer() {
    }

    public Developer(String name, int foundedYear, String country, String imageName) {
        this.name = name;
        this.foundedYear = foundedYear;
        this.country = country;
        this.imageName = imageName;
        logger.info("Created new Developer: {} ({}, {}, {})", name, foundedYear, country, imageName);

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getFoundedYear() {
        return foundedYear;
    }

    public void setFoundedYear(int foundedYear) {
        this.foundedYear = foundedYear;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public List<Game> getGames() {
        return games;
    }

    public void setGames(List<Game> games) {
        this.games = games;
    }

    public void addGame(Game game) {
        if (!games.contains(game)) {
            games.add(game);
            game.getDevelopers().add(this);
            logger.info("Added game '{}' to developer '{}'", game.getName(), this.name);

        }
    }

    public void removeGame(Game game) {
        if (games.contains(game)) {
            games.remove(game);
            game.getDevelopers().remove(this);
            logger.info("Removed game '{}' from developer '{}'", game.getName(), this.name);

        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Developer developer = (Developer) o;
        return Objects.equals(name, developer.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return String.format("Developer{id=%d, name='%s', foundedYear=%d, country='%s'}", id, name, foundedYear, country);
    }
}
