package be.kdg.programming3.mycompany.service.SpringData;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.domain.GameGenre;
import be.kdg.programming3.mycompany.domain.Platform;
import be.kdg.programming3.mycompany.exception.DuplicateGameNameException;
import be.kdg.programming3.mycompany.repository.SpringData.DeveloperRepository;
import be.kdg.programming3.mycompany.repository.SpringData.GameDeveloperRepository;
import be.kdg.programming3.mycompany.repository.SpringData.GameRepository;
import be.kdg.programming3.mycompany.service.GameService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Profile("springdata")
public class GameServiceSpringDataImpl implements GameService {
    private static final Logger logger = LoggerFactory.getLogger(GameServiceSpringDataImpl.class);

    private final GameRepository gameRepository;
    private final DeveloperRepository developerRepository;
    private final GameDeveloperRepository gameDeveloperRepository;

    public GameServiceSpringDataImpl(GameRepository gameRepository,
                                     DeveloperRepository developerRepository,
                                     GameDeveloperRepository gameDeveloperRepository) {
        this.gameRepository = gameRepository;
        this.developerRepository = developerRepository;
        this.gameDeveloperRepository = gameDeveloperRepository;
    }

    @Override
    public Game getGameById(int id) {
        return gameRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Game not found with id: " + id)
        );
    }

    @Override
    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    @Override
    public void addGame(Game game) {
        if (gameRepository.existsByName(game.getName())) {
            logger.warn("Duplicate game name detected: " + game.getName());
            throw new DuplicateGameNameException(game.getName());
        }
        gameRepository.save(game);
    }

    @Override
    public List<Game> filterGames(String genre, Integer releaseYear, Double price) {
        GameGenre gameGenre = null;
        if (genre != null && !genre.isEmpty()) {
            gameGenre = GameGenre.valueOf(genre.toUpperCase());
        }
        return gameRepository.filterGames(gameGenre, releaseYear, price);
    }

    @Override
    @Transactional
    public void addDeveloperToGame(int gameId, int developerId) {
        Game game = gameRepository.findById(gameId).orElseThrow(
                () -> new IllegalArgumentException("Game not found with id: " + gameId)
        );
        Developer developer = developerRepository.findById(developerId).orElseThrow(
                () -> new IllegalArgumentException("Developer not found with id: " + developerId)
        );
        game.getDevelopers().add(developer);
        gameRepository.save(game);
    }

    @Override
    @Transactional
    public void removeDeveloperFromGame(int gameId, int developerId) {
        Game game = gameRepository.findById(gameId).orElseThrow(
                () -> new IllegalArgumentException("Game not found with id: " + gameId)
        );
        Developer developer = developerRepository.findById(developerId).orElseThrow(
                () -> new IllegalArgumentException("Developer not found with id: " + developerId)
        );
        game.getDevelopers().remove(developer);
        gameRepository.save(game);
    }

    @Override
    @Transactional
    public void deleteGame(int id) {
        Game game = gameRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Game not found with id: " + id)
        );

        // Clear associations with platforms
        game.getPlatforms().forEach(platform -> platform.getGames().remove(game));
        game.getPlatforms().clear();

        // Clear associations with developers
        game.getDevelopers().forEach(developer -> developer.getGames().remove(game));
        game.getDevelopers().clear();

        gameRepository.save(game);
        gameRepository.deleteById(id);
    }

    @Override
    public List<Game> findGamesByName(String name) {
        return gameRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<Game> findGamesByDeveloperName(String developerName) {
        return gameRepository.findGamesByDeveloperName(developerName);
    }


    @Override
    public List<Developer> getAllDevelopers() {
        return developerRepository.findAll();
    }

    @Override
    public List<Developer> getDevelopersByIds(List<Integer> ids) {
        return developerRepository.findAllById(ids);
    }

    @Override
    public List<Developer> getDevelopersByGameId(int gameId) {
        return gameDeveloperRepository.getDevelopersByGameId(gameId);
    }

    @Override
    public List<Platform> getAllPlatforms() {
        return gameRepository.findAll().stream()
                .flatMap(game -> game.getPlatforms().stream())
                .distinct()
                .toList();
    }

    @Override
    public List<Platform> getPlatformsByIds(List<Integer> ids) {
        return getAllPlatforms().stream()
                .filter(platform -> ids.contains(platform.getId()))
                .toList();
    }

}
