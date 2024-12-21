package be.kdg.programming3.mycompany.repository.SpringData;

import be.kdg.programming3.mycompany.domain.Developer;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("springdata")
public interface DeveloperRepository extends JpaRepository<Developer, Integer> {

    List<Developer> findByCountryContainingIgnoreCase(String country);

    @Query("SELECT d FROM Developer d JOIN d.games g WHERE LOWER(g.name) LIKE LOWER(CONCAT('%', :gameName, '%'))")
    List<Developer> findDevelopersByGameName(String gameName);
}
