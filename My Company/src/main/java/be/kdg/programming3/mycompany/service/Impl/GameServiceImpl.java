package be.kdg.programming3.mycompany.service.Impl;

<<<<<<< HEAD
=======
import be.kdg.programming3.mycompany.domain.Developer;
>>>>>>> 2b72c40 (week 5)
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.DataFactory;
import be.kdg.programming3.mycompany.repository.GameRepository;
import be.kdg.programming3.mycompany.service.GameService;
<<<<<<< HEAD
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameServiceImpl implements GameService {
    private final GameRepository gameRepository;

    @Autowired
=======
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;

>>>>>>> 2b72c40 (week 5)
    public GameServiceImpl(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Override
<<<<<<< HEAD
    public List<Game> getAllGames() {
        return DataFactory.games;
    }

=======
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



>>>>>>> 2b72c40 (week 5)
    @Override
    public void addGame(Game game) {
        DataFactory.games.add(game);
    }
<<<<<<< HEAD
=======

    @Override
    public List<Game> filterGames(String genre, Integer releaseYear, Double price) {
        return DataFactory.games.stream()
                .filter(game -> (genre == null || genre.isEmpty() || game.getGenre().toString().equalsIgnoreCase(genre)))
                .filter(game -> (releaseYear == null || game.getReleaseDate().getYear() == releaseYear))
                .filter(game -> (price == null || game.getPrice() <= price))
                .collect(Collectors.toList());
    }



>>>>>>> 2b72c40 (week 5)
}
