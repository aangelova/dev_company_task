package be.kdg.programming3.mycompany.repository.SpringData;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.domain.GameGenre;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("springdata")
public interface GameRepository extends JpaRepository<Game, Integer> {

    List<Game> findByNameContainingIgnoreCase(String name);

    @Query("SELECT g FROM Game g JOIN g.developers d WHERE LOWER(d.name) LIKE LOWER(CONCAT('%', :developerName, '%'))")
    List<Game> findGamesByDeveloperName(String developerName);


    @Query("SELECT g FROM Game g " +
            "WHERE (:genre IS NULL OR g.genre = :genre) " +
            "AND (:releaseYear IS NULL OR YEAR(g.releaseDate) = :releaseYear) " +
            "AND (:price IS NULL OR g.price <= :price)")
    List<Game> filterGames(GameGenre genre, Integer releaseYear, Double price);


    boolean existsByName(String name);
}
