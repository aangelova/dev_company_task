<<<<<<< HEAD
package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.GameRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
=======
//package be.kdg.programming3.mycompany.service.Impl;
//
//import be.kdg.programming3.mycompany.domain.Game;
//import be.kdg.programming3.mycompany.repository.GameRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Repository
//public class GameRepositoryImpl implements GameRepository {
//    private List<Game> games = new ArrayList<>();
//
//    @Override
//    public List<Game> getAllGames() {
//        return games;
//    }
//
//    @Override
//    public void addGame(Game game) {
//        games.add(game);
//    }
//}



package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.DataFactory;
import be.kdg.programming3.mycompany.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

>>>>>>> 2b72c40 (week 5)
import java.util.List;

@Repository
public class GameRepositoryImpl implements GameRepository {
<<<<<<< HEAD
    private List<Game> games = new ArrayList<>();

    @Override
    public List<Game> getAllGames() {
        return games;
=======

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
>>>>>>> 2b72c40 (week 5)
    }

    @Override
    public void addGame(Game game) {
<<<<<<< HEAD
        games.add(game);
    }
}
=======
        dataFactory.getGames().add(game);
        System.out.println("Game added: " + game);
    }



}
>>>>>>> 2b72c40 (week 5)
