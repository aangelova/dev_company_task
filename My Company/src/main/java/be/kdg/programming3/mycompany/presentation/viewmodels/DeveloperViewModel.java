package be.kdg.programming3.mycompany.presentation.viewmodels;

import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;

public class DeveloperViewModel {
    @NotEmpty(message = "{developer.name.notEmpty}")
    private String name;

    @Positive(message = "{developer.foundedYear.positive}")
    @Max(value = 2024, message = "{developer.foundedYear.max}")
    private int foundedYear;

    @NotEmpty(message = "{developer.country.notEmpty}")
    private String country;

    @NotEmpty(message = "{developer.imageName.notEmpty}")
    private String imageName;

    public @NotEmpty(message = "{developer.name.notEmpty}") String getName() {
        return name;
    }

    public void setName(@NotEmpty(message = "{developer.name.notEmpty}") String name) {
        this.name = name;
    }

    @Positive(message = "{developer.foundedYear.positive}")
    @Max(value = 2024, message = "{developer.foundedYear.max}")
    public int getFoundedYear() {
        return foundedYear;
    }

    public void setFoundedYear(@Positive(message = "{developer.foundedYear.positive}") @Max(value = 2024, message = "{developer.foundedYear.max}") int foundedYear) {
        this.foundedYear = foundedYear;
    }

    public @NotEmpty(message = "{developer.country.notEmpty}") String getCountry() {
        return country;
    }

    public void setCountry(@NotEmpty(message = "{developer.country.notEmpty}") String country) {
        this.country = country;
    }

    public @NotEmpty(message = "{developer.imageName.notEmpty}") String getImageName() {
        return imageName;
    }

    public void setImageName(@NotEmpty(message = "{developer.imageName.notEmpty}") String imageName) {
        this.imageName = imageName;
    }


    private List<Integer> gameIds = new ArrayList<>();

    public List<Integer> getGameIds() {
        return gameIds;
    }

    public void setGameIds(List<Integer> gameIds) {
        this.gameIds = gameIds;
    }

}

