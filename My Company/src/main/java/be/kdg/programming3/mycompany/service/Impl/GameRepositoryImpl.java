package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.DataFactory;
import be.kdg.programming3.mycompany.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("default")
public class GameRepositoryImpl implements GameRepository {

    private final DataFactory dataFactory;

    @Autowired
    public GameRepositoryImpl(DataFactory dataFactory) {
        this.dataFactory = dataFactory;
        System.out.println("GameRepositoryImpl instantiated");
    }

    @Override
    public List<Game> getAllGames() {
        System.out.println("Repository found games: " + dataFactory.getGames().size());
        return dataFactory.getGames();
    }

    @Override
    public Game getGameById(int id) {
        return dataFactory.getGames()
                .stream()
                .filter(game -> game.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void addGame(Game game) {
        dataFactory.getGames().add(game);
        System.out.println("Game added: " + game);
    }

    @Override
    public void deleteGame(int id) {
        dataFactory.getGames().removeIf(game -> game.getId() == id);
        System.out.println("Game deleted with ID: " + id);
    }


    @Override
    public boolean existsByName(String name) {
        return dataFactory.getGames().stream()
                .anyMatch(game -> game.getName().equalsIgnoreCase(name));
    }

    @Override
    public List<Game> findByNameContainingIgnoreCase(String name) {
        return dataFactory.getGames().stream()
                .filter(game -> game.getName() != null &&
                        game.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    @Override
    public List<Game> getGamesByIds(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return List.of();

        return dataFactory.getGames().stream()
                .filter(game -> ids.contains(game.getId()))
                .toList();
    }

    @Override
    public List<Game> findGamesByDeveloperName(String developerName) {
        return dataFactory.getGames().stream()
                .filter(game -> game.getDevelopers().stream()
                        .anyMatch(dev -> dev.getName().toLowerCase().contains(developerName.toLowerCase())))
                .toList();
    }

}
