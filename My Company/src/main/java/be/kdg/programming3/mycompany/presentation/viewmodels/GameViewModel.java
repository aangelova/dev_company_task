package be.kdg.programming3.mycompany.presentation.viewmodels;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GameViewModel {
    @NotEmpty(message = "{game.name.notEmpty}")
    private String name;

    @NotNull(message = "{game.releaseDate.notNull}")
    private LocalDate releaseDate;

    @Positive(message = "{game.price.positive}")
    private double price;

    @NotNull(message = "{game.genre.notNull}")
    private String genre;

    @NotEmpty(message = "{game.imageName.notEmpty}")
    private String imageName;

    public @NotEmpty(message = "{game.name.notEmpty}") String getName() {
        return name;
    }

    public void setName(@NotEmpty(message = "{game.name.notEmpty}") String name) {
        this.name = name;
    }

    public @NotNull(message = "{game.releaseDate.notNull}") LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(@NotNull(message = "{game.releaseDate.notNull}") LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    @Positive(message = "{game.price.positive}")
    public double getPrice() {
        return price;
    }

    public void setPrice(@Positive(message = "{game.price.positive}") double price) {
        this.price = price;
    }

    public @NotNull(message = "{game.genre.notNull}") String getGenre() {
        return genre;
    }

    public void setGenre(@NotNull(message = "{game.genre.notNull}") String genre) {
        this.genre = genre;
    }

    public @NotEmpty(message = "{game.imageName.notEmpty}") String getImageName() {
        return imageName;
    }

    public void setImageName(@NotEmpty(message = "{game.imageName.notEmpty}") String imageName) {
        this.imageName = imageName;
    }

    private List<Integer> developerIds = new ArrayList<>();

    public List<Integer> getDeveloperIds() {
        return developerIds;
    }

    public void setDeveloperIds(List<Integer> developerIds) {
        this.developerIds = developerIds;
    }

    private List<Integer> platformIds = new ArrayList<>();

    public List<Integer> getPlatformIds() {
        return platformIds;
    }

    public void setPlatformIds(List<Integer> platformIds) {
        this.platformIds = platformIds;
    }


}
