package be.kdg.programming3.mycompany.repository.JDBC;

import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.domain.GameGenre;
import be.kdg.programming3.mycompany.repository.GameRepository;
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
public class GameJdbcRepository implements GameRepository {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public GameJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Game> getAllGames() {
        String sql = "SELECT * FROM game";
        return jdbcTemplate.query(sql, new GameRowMapper());
    }

    @Override
    public void addGame(Game game) {
        String sql = "INSERT INTO game (name, release_date, price, genre, image_name) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, game.getName(), game.getReleaseDate(), game.getPrice(), game.getGenre().toString(), game.getImageName());
    }

    private static class GameRowMapper implements RowMapper<Game> {
        @Override
        public Game mapRow(ResultSet rs, int rowNum) throws SQLException {
            Game game = new Game();
            game.setName(rs.getString("name"));
            game.setReleaseDate(rs.getDate("release_date").toLocalDate());
            game.setPrice(rs.getDouble("price"));
            game.setGenre(GameGenre.valueOf(rs.getString("genre")));
            game.setImageName(rs.getString("image_name"));
            return game;
        }
    }
}