package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.domain.GameGenre;
import be.kdg.programming3.mycompany.exception.DuplicateGameNameException;
import be.kdg.programming3.mycompany.repository.GameDeveloperRepository;
import be.kdg.programming3.mycompany.repository.GameRepository;
import be.kdg.programming3.mycompany.service.GameService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Profile({"dev", "prod"})
public class GameServiceImpl implements GameService {
    private static final Logger logger = LoggerFactory.getLogger(GameServiceImpl.class);

    private final GameRepository gameRepository;
    private final GameDeveloperRepository gameDeveloperRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public GameServiceImpl(GameRepository gameRepository, GameDeveloperRepository gameDeveloperRepository) {
        this.gameRepository = gameRepository;
        this.gameDeveloperRepository = gameDeveloperRepository;
    }

    @Override
    public Game getGameById(int id) {
        return gameRepository.getGameById(id);
    }

    @Override
    public List<Game> getAllGames() {
        return gameRepository.getAllGames();
    }

    @Override
    public void addGame(Game game) {
        if (gameRepository.existsByName(game.getName())) {
            logger.warn("Duplicate game name detected: " + game.getName());
            throw new DuplicateGameNameException(game.getName());
        }
        gameRepository.addGame(game);
    }

    @Override
    public List<Game> filterGames(String genre, Integer releaseYear, Double price) {
        StringBuilder queryBuilder = new StringBuilder("SELECT g FROM Game g WHERE 1=1");

        if (genre != null && !genre.isEmpty()) {
            queryBuilder.append(" AND g.genre = :genre");
        }
        if (releaseYear != null) {
            queryBuilder.append(" AND g.releaseDate BETWEEN :startDate AND :endDate");
        }
        if (price != null) {
            queryBuilder.append(" AND g.price <= :price");
        }

        var query = entityManager.createQuery(queryBuilder.toString(), Game.class);

        if (genre != null && !genre.isEmpty()) {
            query.setParameter("genre", GameGenre.valueOf(genre.toUpperCase()));
        }
        if (releaseYear != null) {
            query.setParameter("startDate", java.time.LocalDate.of(releaseYear, 1, 1));
            query.setParameter("endDate", java.time.LocalDate.of(releaseYear, 12, 31));
        }
        if (price != null) {
            query.setParameter("price", price);
        }

        return query.getResultList();
    }

    @Override
    public void addDeveloperToGame(int gameId, int developerId) {
        gameDeveloperRepository.addDeveloperToGame(gameId, developerId);
    }

    @Override
    public void removeDeveloperFromGame(int gameId, int developerId) {
        gameDeveloperRepository.removeDeveloperFromGame(gameId, developerId);
    }

    @Override
    @Transactional
    public void deleteGame(int id) {
        Game game = gameRepository.getGameById(id);

        if (game == null) {
            throw new IllegalArgumentException("Game not found with id: " + id);
        }

        // Clear associations with platforms
        game.getPlatforms().forEach(platform -> platform.getGames().remove(game));
        game.getPlatforms().clear();

        // Clear associations with developers
        game.getDevelopers().forEach(developer -> developer.getGames().remove(game));
        game.getDevelopers().clear();

        entityManager.merge(game);
        gameRepository.deleteGame(id);
    }


    @Override
    public List<Game> findGamesByName(String name) {
        return gameRepository.findByNameContainingIgnoreCase(name);
    }

}
