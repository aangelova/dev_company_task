package be.kdg.programming3.mycompany.repository.JPA;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.GameRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Profile("prod")
public class JPAGameRepository implements GameRepository {

    @PersistenceContext
    private EntityManager entityManager;




    @Override
    public List<Game> getAllGames() {
        return entityManager.createQuery("SELECT g FROM Game g", Game.class).getResultList();
    }





    @Override
    @Transactional
    public void addGame(Game game) {
        if (game.getId() == 0) {
            entityManager.persist(game); // Persist new game
        } else {
            entityManager.merge(game); // Update existing game
        }
    }





    @Override
    @Transactional
    public void deleteGame(int id) {
        Game game = entityManager.find(Game.class, id);
        if (game != null) {
            // Remove the game from all associated developers
            for (Developer developer : game.getDevelopers()) {
                developer.getGames().remove(game);
            }
            game.getDevelopers().clear(); // Clear the relationship list

            // remove the game
            entityManager.remove(game);
        }
    }


    @Override
    public Game getGameById(int id) {
        return entityManager.find(Game.class, id);
    }


    @Override
    public boolean existsByName(String name) {
        TypedQuery<Long> query = entityManager.createQuery(
                "SELECT COUNT(g) FROM Game g WHERE g.name = :name", Long.class
        );
        query.setParameter("name", name);
        return query.getSingleResult() > 0;
    }

    @Override
    public List<Game> findByNameContainingIgnoreCase(String name) {
        return entityManager.createQuery(
                        "SELECT g FROM Game g WHERE LOWER(g.name) LIKE LOWER(CONCAT('%', :name, '%'))",
                        Game.class
                ).setParameter("name", name)
                .getResultList();
    }

    @Override
    public List<Game> getGamesByIds(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return List.of();

        return entityManager.createQuery(
                        "SELECT g FROM Game g WHERE g.id IN :ids", Game.class)
                .setParameter("ids", ids)
                .getResultList();
    }


    @Override
    public List<Game> findGamesByDeveloperName(String developerName) {
        return entityManager.createQuery("""
        SELECT g FROM Game g
        JOIN g.developers d
        WHERE LOWER(d.name) LIKE LOWER(CONCAT('%', :developerName, '%'))
        """, Game.class)
                .setParameter("developerName", developerName)
                .getResultList();
    }


}
