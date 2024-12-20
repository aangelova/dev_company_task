package be.kdg.programming3.mycompany.repository.JPA;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.GameDeveloperRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("prod")
public class JPAGameDeveloperRepository implements GameDeveloperRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void addGameDeveloperRelation(int gameId, int developerId) {
        Game game = entityManager.find(Game.class, gameId);
        Developer developer = entityManager.find(Developer.class, developerId);
        if (game != null && developer != null) {
            game.addDeveloper(developer);
            developer.addGame(game);
            entityManager.merge(game);
            entityManager.merge(developer);
        }
    }

    @Override
    public void deleteGameDeveloperRelation(int gameId, int developerId) {
        Game game = entityManager.find(Game.class, gameId);
        Developer developer = entityManager.find(Developer.class, developerId);
        if (game != null && developer != null) {
            game.getDevelopers().remove(developer);
            developer.getGames().remove(game);
            entityManager.merge(game);
            entityManager.merge(developer);
        }
    }

    @Override
    public void addDeveloperToGame(int gameId, int developerId) {
        addGameDeveloperRelation(gameId, developerId);
    }

    @Override
    public void removeDeveloperFromGame(int gameId, int developerId) {
        deleteGameDeveloperRelation(gameId, developerId);
    }

    @Override
    public void addGameToDeveloper(int developerId, int gameId) {
        addGameDeveloperRelation(gameId, developerId);
    }

    @Override
    public void removeGameFromDeveloper(int developerId, int gameId) {
        deleteGameDeveloperRelation(gameId, developerId);
    }

    @Override
    public List<Developer> getDevelopersByGameId(int gameId) {
        return entityManager.createQuery(
                        "SELECT d FROM Developer d JOIN d.games g WHERE g.id = :gameId", Developer.class)
                .setParameter("gameId", gameId)
                .getResultList();
    }

    @Override
    public List<Game> getGamesByDeveloperId(int developerId) {
        return entityManager.createQuery(
                        "SELECT g FROM Game g JOIN g.developers d WHERE d.id = :developerId", Game.class)
                .setParameter("developerId", developerId)
                .getResultList();
    }
}
