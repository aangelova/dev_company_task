package be.kdg.programming3.mycompany.repository;
import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.domain.GameGenre;
import be.kdg.programming3.mycompany.domain.Platform;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DataFactory {
    public static List<Game> games = new ArrayList<>();
    public static List<Developer> developers = new ArrayList<>();

    public static void seed() {

        Platform pc = new Platform("PC", "Various", 1980);
        Platform ps5 = new Platform("PlayStation 5", "Sony", 2020);


        Developer dev1 = new Developer("Jacob", 1984, "USA");
        Developer dev2 = new Developer("Jan", 1994, "Poland");
        Developer dev3 = new Developer("Daan", 1999, "Netherlands");
        Developer dev4 = new Developer("Noah", 1984, "Belgium");
        Developer dev5 = new Developer("Alexander", 2000, "Bulgaria");
        Developer dev6 = new Developer("Lucas", 2003, "Denmark");
        Developer dev7 = new Developer("Matthew", 1997, "Malta");
        Developer dev8 = new Developer("Hugo", 2001, "Spain");



        Game game1 = new Game("Cyberpunk 2077", LocalDate.of(2020, 12, 10), 59.99, GameGenre.RPG);
        Game game2 = new Game("The Last of Us Part II", LocalDate.of(2020, 6, 19), 69.99, GameGenre.ACTION);
        Game game3 = new Game("Uncharted 4: A Thief's End", LocalDate.of(2016, 5, 10), 55.49, GameGenre.ADVENTURE);
        Game game4 = new Game("Grand Theft Auto IV", LocalDate.of(2008, 4, 29), 13.99, GameGenre.ADVENTURE);
        Game game5 = new Game("FIFA 06", LocalDate.of(2005, 9, 30), 9.99, GameGenre.SPORTS);
        Game game6 = new Game("Far Cry 3", LocalDate.of(2012, 11, 29), 23.99, GameGenre.ACTION);
        Game game7 = new Game("Microsoft Flight Simulator", LocalDate.of(2020, 8, 18), 54.99, GameGenre.SIMULATION);






        game1.addDeveloper(dev2);
        game2.addDeveloper(dev1);
        game3.addDeveloper(dev1);
        game3.addDeveloper(dev3);
        game4.addDeveloper(dev8);
        game5.addDeveloper(dev6);
        game5.addDeveloper(dev1);
        game5.addDeveloper(dev4);
        game6.addDeveloper(dev6);
        game6.addDeveloper(dev8);
        game7.addDeveloper(dev7);
        game7.addDeveloper(dev5);
        game7.addDeveloper(dev6);



        games.add(game1);
        games.add(game2);
        games.add(game3);
        games.add(game4);
        games.add(game5);
        games.add(game6);
        games.add(game7);


        developers.add(dev1);
        developers.add(dev2);
        developers.add(dev3);
        developers.add(dev4);
        developers.add(dev5);
        developers.add(dev6);
        developers.add(dev7);
        developers.add(dev8);

    }
}
