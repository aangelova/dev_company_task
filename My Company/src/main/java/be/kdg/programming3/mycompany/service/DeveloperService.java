package be.kdg.programming3.mycompany.service;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;

import java.util.List;


public interface DeveloperService {
    List<Developer> getAllDevelopers();
    void addDeveloper(Developer developer);
    void addGameToDeveloper(int developerId, int gameId);
    void removeGameFromDeveloper(int developerId, int gameId);
    Developer getDeveloperById(int id);
    void deleteDeveloper(int id);
    List<Developer> searchDevelopersByCountry(String country);
    public List<Game> getAllGames();
    public List<Game> getGamesByIds(List<Integer> ids);


}
