package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.GameRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class GameRepositoryImpl implements GameRepository {
    private List<Game> games = new ArrayList<>();

    @Override
    public List<Game> getAllGames() {
        return games;
    }

    @Override
    public void addGame(Game game) {
        games.add(game);
    }
}