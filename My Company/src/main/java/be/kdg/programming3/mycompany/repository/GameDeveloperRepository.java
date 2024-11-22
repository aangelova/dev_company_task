package be.kdg.programming3.mycompany.repository;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;

import java.util.List;

public interface GameDeveloperRepository {
    void addGameDeveloperRelation(int gameId, int developerId);
    void deleteGameDeveloperRelation(int gameId, int developerId);

    void addDeveloperToGame(int gameId, int developerId);
    void removeDeveloperFromGame(int gameId, int developerId);
    void addGameToDeveloper(int developerId, int gameId);
    void removeGameFromDeveloper(int developerId, int gameId);

    List<Developer> getDevelopersByGameId(int gameId);
    List<Game> getGamesByDeveloperId(int developerId);

}
