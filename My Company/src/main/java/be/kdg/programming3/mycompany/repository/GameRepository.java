package be.kdg.programming3.mycompany.repository;

import be.kdg.programming3.mycompany.domain.Game;
import java.util.List;

public interface GameRepository {
    List<Game> getAllGames();
    void addGame(Game game);
    void deleteGame(int id);
    Game getGameById(int id);


    boolean existsByName(String name);

    List<Game> findByNameContainingIgnoreCase(String name);

    List<Game> getGamesByIds(List<Integer> ids);

    List<Game> findGamesByDeveloperName(String developerName);

}
