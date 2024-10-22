package be.kdg.programming3.mycompany.service;

import be.kdg.programming3.mycompany.domain.Game;

import java.util.List;

public interface GameService {
    List<Game> getAllGames();
    void addGame(Game game);
<<<<<<< HEAD
}
=======
    List<Game> filterGames(String genre, Integer releaseYear, Double price);
    Game getGameById(int id);
}



>>>>>>> 2b72c40 (week 5)
