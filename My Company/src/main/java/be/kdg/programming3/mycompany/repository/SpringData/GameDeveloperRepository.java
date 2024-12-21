package be.kdg.programming3.mycompany.repository.SpringData;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("springdata")
public interface GameDeveloperRepository extends JpaRepository<Game, Integer> {

    // Get all developers for a specific game
    @Query("SELECT d FROM Developer d JOIN d.games g WHERE g.id = :gameId")
    List<Developer> getDevelopersByGameId(int gameId);

    // Get all games for a specific developer
    @Query("SELECT g FROM Game g JOIN g.developers d WHERE d.id = :developerId")
    List<Game> getGamesByDeveloperId(int developerId);

}
