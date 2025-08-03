package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.DeveloperRepository;
import be.kdg.programming3.mycompany.repository.GameDeveloperRepository;
import be.kdg.programming3.mycompany.repository.GameRepository;
import be.kdg.programming3.mycompany.repository.JDBC.GameDeveloperJdbcRepository;
import be.kdg.programming3.mycompany.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Profile({"dev", "prod"})
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository developerRepository;
    private final GameDeveloperRepository gameDeveloperRepository;
//    private final be.kdg.programming3.mycompany.repository.JDBC.GameJdbcRepository gameRepository;
    private final GameRepository gameRepository;

    @Autowired
    public DeveloperServiceImpl(
            DeveloperRepository developerRepository,
            GameDeveloperRepository gameDeveloperRepository,
            GameRepository gameRepository // now this is generic
    ) {
        this.developerRepository = developerRepository;
        this.gameDeveloperRepository = gameDeveloperRepository;
        this.gameRepository = gameRepository;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        return developerRepository.getAllDevelopers();
    }

    @Override
    public void addDeveloper(Developer developer) {
        developerRepository.addDeveloper(developer);
    }

    @Override
    public void addGameToDeveloper(int developerId, int gameId) {
        gameDeveloperRepository.addGameToDeveloper(developerId, gameId);
    }

    @Override
    public void removeGameFromDeveloper(int developerId, int gameId) {
        gameDeveloperRepository.removeGameFromDeveloper(developerId, gameId);
    }

    @Override
    public Developer getDeveloperById(int id) {
        return developerRepository.getDeveloperById(id);
    }

    @Override
    @Transactional
    public void deleteDeveloper(int id) {
        developerRepository.deleteDeveloper(id);
    }

    @Override
    public List<Developer> searchDevelopersByCountry(String country) {
        return developerRepository.findByCountryContainingIgnoreCase(country);
    }

    @Override
    public List<Game> getAllGames() {
        return gameRepository.getAllGames();
    }

    @Override
    public List<Game> getGamesByIds(List<Integer> ids) {
        return gameRepository.getGamesByIds(ids);
    }
}
