package be.kdg.programming3.mycompany.service;

import be.kdg.programming3.mycompany.domain.Game;

import java.util.List;

public interface GameService {
    List<Game> getAllGames();
    void addGame(Game game);
}
