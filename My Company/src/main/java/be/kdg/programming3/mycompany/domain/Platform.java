package be.kdg.programming3.mycompany.domain;

import java.util.ArrayList;
import java.util.List;

public class Platform {
    private String name;
    private String manufacturer;
    private int releaseYear;
    private List<Game> games;

    public Platform(String name, String manufacturer, int releaseYear) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.releaseYear = releaseYear;
        this.games = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getManufacturer() { return manufacturer; }
    public int getReleaseYear() { return releaseYear; }

    public void addGame(Game game) {
        if (!games.contains(game)) {
            games.add(game);
        }
    }

    @Override
    public String toString() {
        return String.format("be.kdg.programming3.mycompany.domain.Platform{name='%s', manufacturer='%s', releaseYear=%d}", name, manufacturer, releaseYear);
    }
}

