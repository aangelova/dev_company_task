package be.kdg.programming3.mycompany.repository.JPA;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.DeveloperRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Profile("prod")
public class JPADeveloperRepository implements DeveloperRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Developer> getAllDevelopers() {
        return entityManager.createQuery("SELECT d FROM Developer d", Developer.class).getResultList();
    }


    @Override
    @Transactional
    public void addDeveloper(Developer developer) {
        if (developer.getId() == 0) { // New developer
            entityManager.persist(developer);
        } else { // Update existing developer
            entityManager.merge(developer);
        }
    }


    @Override
    public Developer getDeveloperById(int id) {
        return entityManager.find(Developer.class, id);
    }

    @Override
    @Transactional
    public void deleteDeveloper(int id) {
        Developer developer = entityManager.find(Developer.class, id);
        if (developer != null) {
            // Remove the developer from games
            for (Game game : developer.getGames()) {
                game.getDevelopers().remove(developer);
            }
            developer.getGames().clear(); // Clear the relationship list

            // remove the developer
            entityManager.remove(developer);
        }
    }

    @Override
    public List<Developer> findByCountryContainingIgnoreCase(String country) {
        return entityManager.createQuery(
                        "SELECT d FROM Developer d WHERE LOWER(d.country) LIKE LOWER(CONCAT('%', :country, '%'))",
                        Developer.class
                ).setParameter("country", country)
                .getResultList();
    }

    @Override
    public List<Developer> getDevelopersByIds(List<Integer> ids) {
        return entityManager.createQuery(
                        "SELECT d FROM Developer d WHERE d.id IN :ids", Developer.class)
                .setParameter("ids", ids)
                .getResultList();
    }



}
