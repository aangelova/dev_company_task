package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.GameDeveloperRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile({"default", "springdata"})

public class GameDeveloperRepositoryImpl implements GameDeveloperRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void addGameDeveloperRelation(int gameId, int developerId) {
        entityManager.createNativeQuery("INSERT INTO game_developer (game_id, developer_id) VALUES (:gameId, :developerId)")
                .setParameter("gameId", gameId)
                .setParameter("developerId", developerId)
                .executeUpdate();
    }

    @Override
    @Transactional
    public void deleteGameDeveloperRelation(int gameId, int developerId) {
        entityManager.createNativeQuery("DELETE FROM game_developer WHERE game_id = :gameId AND developer_id = :developerId")
                .setParameter("gameId", gameId)
                .setParameter("developerId", developerId)
                .executeUpdate();
    }

    @Override
    @Transactional
    public void addDeveloperToGame(int gameId, int developerId) {
        addGameDeveloperRelation(gameId, developerId);
    }

    @Override
    @Transactional
    public void removeDeveloperFromGame(int gameId, int developerId) {
        deleteGameDeveloperRelation(gameId, developerId);
    }

    @Override
    @Transactional
    public void addGameToDeveloper(int developerId, int gameId) {
        addGameDeveloperRelation(gameId, developerId);
    }

    @Override
    @Transactional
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
