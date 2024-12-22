package be.kdg.programming3.mycompany.service;

import be.kdg.programming3.mycompany.domain.Game;

import java.util.List;

public interface GameService {
    List<Game> getAllGames();
    void addGame(Game game);
    List<Game> filterGames(String genre, Integer releaseYear, Double price);
    Game getGameById(int id);
    void addDeveloperToGame(int gameId, int developerId);
    void removeDeveloperFromGame(int gameId, int developerId);
    void deleteGame(int id);

    List<Game> findGamesByName(String name);
}



