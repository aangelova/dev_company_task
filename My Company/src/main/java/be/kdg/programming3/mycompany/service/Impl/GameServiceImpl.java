package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.DataFactory;
import be.kdg.programming3.mycompany.repository.GameRepository;
import be.kdg.programming3.mycompany.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameServiceImpl implements GameService {
    private final GameRepository gameRepository;

    @Autowired
    public GameServiceImpl(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Override
    public List<Game> getAllGames() {
        return DataFactory.games;
    }

    @Override
    public void addGame(Game game) {
        DataFactory.games.add(game);
    }
}
