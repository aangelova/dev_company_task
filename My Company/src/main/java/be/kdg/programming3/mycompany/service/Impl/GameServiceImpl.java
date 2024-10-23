package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.DataFactory;
import be.kdg.programming3.mycompany.repository.GameRepository;
import be.kdg.programming3.mycompany.service.GameService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;

    public GameServiceImpl(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Override
    public Game getGameById(int id) {
        return DataFactory.games.stream()
                .filter(game -> game.getId() == id)
                .findFirst()
                .orElse(null);
    }


    @Override
    public List<Game> getAllGames() {
        return gameRepository.getAllGames();
    }



    @Override
    public void addGame(Game game) {
        DataFactory.games.add(game);
    }

    @Override
    public List<Game> filterGames(String genre, Integer releaseYear, Double price) {
        return DataFactory.games.stream()
                .filter(game -> (genre == null || genre.isEmpty() || game.getGenre().toString().equalsIgnoreCase(genre)))
                .filter(game -> (releaseYear == null || game.getReleaseDate().getYear() == releaseYear))
                .filter(game -> (price == null || game.getPrice() <= price))
                .collect(Collectors.toList());
    }



}
