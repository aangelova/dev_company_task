package be.kdg.programming3.mycompany.service.SpringData;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.SpringData.DeveloperRepository;
import be.kdg.programming3.mycompany.repository.SpringData.GameDeveloperRepository;
import be.kdg.programming3.mycompany.repository.SpringData.GameRepository;
import be.kdg.programming3.mycompany.service.DeveloperService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Profile("springdata")
public class DeveloperServiceSpringDataImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final GameRepository gameRepository;
    private final GameDeveloperRepository gameDeveloperRepository; // Added this repository

    public DeveloperServiceSpringDataImpl(
            DeveloperRepository developerRepository,
            GameRepository gameRepository,
            GameDeveloperRepository gameDeveloperRepository
    ) {
        this.developerRepository = developerRepository;
        this.gameRepository = gameRepository;
        this.gameDeveloperRepository = gameDeveloperRepository;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        return developerRepository.findAll();
    }

    @Override
    public void addDeveloper(Developer developer) {
        developerRepository.save(developer);
    }

    @Override
    @Transactional
    public void addGameToDeveloper(int developerId, int gameId) {
        Developer developer = developerRepository.findById(developerId).orElseThrow(
                () -> new IllegalArgumentException("Developer not found")
        );
        Game game = gameRepository.findById(gameId).orElseThrow(
                () -> new IllegalArgumentException("Game not found")
        );
        developer.getGames().add(game);
        developerRepository.save(developer);
    }

    @Override
    @Transactional
    public void removeGameFromDeveloper(int developerId, int gameId) {
        Developer developer = developerRepository.findById(developerId).orElseThrow(
                () -> new IllegalArgumentException("Developer not found")
        );
        Game game = gameRepository.findById(gameId).orElseThrow(
                () -> new IllegalArgumentException("Game not found")
        );
        developer.getGames().remove(game);
        developerRepository.save(developer);
    }

    @Override
    public Developer getDeveloperById(int id) {
        return developerRepository.findById(id).orElse(null);
    }

    @Transactional
    public void deleteDeveloper(int developerId) {
        Developer developer = developerRepository.findById(developerId).orElseThrow(
                () -> new IllegalArgumentException("Developer not found")
        );

        for (Game game : developer.getGames()) {
            game.getDevelopers().remove(developer);
            gameRepository.save(game);
        }

        developerRepository.delete(developer);
    }

    public List<Developer> findDevelopersByGameName(String gameName) {
        return gameDeveloperRepository.getDevelopersByGameId(
                gameRepository.findByNameContainingIgnoreCase(gameName)
                        .stream()
                        .map(Game::getId)
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Game not found"))
        );
    }

    public List<Developer> searchDevelopersByCountry(String country) {
        return developerRepository.findByCountryContainingIgnoreCase(country);
    }

    @Override
    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    @Override
    public List<Game> getGamesByIds(List<Integer> ids) {
        return gameRepository.findAllById(ids);
    }

}
