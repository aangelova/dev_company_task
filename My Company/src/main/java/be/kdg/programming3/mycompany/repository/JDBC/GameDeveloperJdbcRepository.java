package be.kdg.programming3.mycompany.repository.JDBC;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.domain.GameGenre;
import be.kdg.programming3.mycompany.repository.GameDeveloperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
@Profile("h2")
public class GameDeveloperJdbcRepository implements GameDeveloperRepository {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public GameDeveloperJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void addGameDeveloperRelation(int gameId, int developerId) {
        String sql = "INSERT INTO game_developer (game_id, developer_id) VALUES (?, ?)";
        jdbcTemplate.update(sql, gameId, developerId);
    }

    @Override
    public void deleteGameDeveloperRelation(int gameId, int developerId) {
        String sql = "DELETE FROM game_developer WHERE game_id = ? AND developer_id = ?";
        jdbcTemplate.update(sql, gameId, developerId);
    }


    @Override
    public void addDeveloperToGame(int gameId, int developerId) {
        addGameDeveloperRelation(gameId, developerId);
    }

    @Override
    public void removeDeveloperFromGame(int gameId, int developerId) {
        deleteGameDeveloperRelation(gameId, developerId);
    }

    @Override
    public void addGameToDeveloper(int developerId, int gameId) {
        addGameDeveloperRelation(gameId, developerId);
    }

    @Override
    public void removeGameFromDeveloper(int developerId, int gameId) {
        deleteGameDeveloperRelation(gameId, developerId);
    }


    @Override
    public List<Developer> getDevelopersByGameId(int gameId) {
        String sql = "SELECT d.* FROM developer d " +
                "JOIN game_developer gd ON d.id = gd.developer_id " +
                "WHERE gd.game_id = ?";
        return jdbcTemplate.query(sql, new DeveloperJdbcRepository.DeveloperRowMapper(), gameId);
    }

    @Override
    public List<Game> getGamesByDeveloperId(int developerId) {
        String sql = "SELECT g.* FROM game g " +
                "JOIN game_developer gd ON g.id = gd.game_id " +
                "WHERE gd.developer_id = ?";
        return jdbcTemplate.query(sql, new GameJdbcRepository.GameRowMapper(), developerId);
    }


    private Developer mapDeveloper(ResultSet rs) throws SQLException {
        Developer developer = new Developer();
        developer.setId(rs.getInt("id"));
        developer.setName(rs.getString("name"));
        developer.setFoundedYear(rs.getInt("founded_year"));
        developer.setCountry(rs.getString("country"));
        developer.setImageName(rs.getString("image_name"));
        return developer;
    }

    private Game mapGame(ResultSet rs) throws SQLException {
        Game game = new Game();
        game.setId(rs.getInt("id"));
        game.setName(rs.getString("name"));
        game.setReleaseDate(rs.getDate("release_date").toLocalDate());
        game.setPrice(rs.getDouble("price"));
        game.setGenre(GameGenre.valueOf(rs.getString("genre")));
        game.setImageName(rs.getString("image_name"));
        return game;
    }


}
