package be.kdg.programming3.mycompany.repository.JDBC;

import be.kdg.programming3.mycompany.domain.Developer;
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
@Profile("dev")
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
    public Game getGameById(int id) {
        String sql = "SELECT * FROM game WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new GameRowMapper(), id);
    }



    @Override
    public void addGame(Game game) {
        String sql = "INSERT INTO game (name, release_date, price, genre, image_name) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, game.getName(), game.getReleaseDate(), game.getPrice(), game.getGenre().toString(), game.getImageName());
    }


    public void addGameToDeveloper(int gameId, int developerId) {
        String sql = "INSERT INTO game_developer (game_id, developer_id) VALUES (?, ?)";
        jdbcTemplate.update(sql, gameId, developerId);
    }

    public List<Developer> getDevelopersByGameId(int gameId) {
        String sql = "SELECT d.* FROM developer d INNER JOIN game_developer gd ON d.id = gd.developer_id WHERE gd.game_id = ?";
        return jdbcTemplate.query(sql,new DeveloperJdbcRepository.DeveloperRowMapper(), gameId);
    }

    public static class GameRowMapper implements RowMapper<Game> {
        @Override
        public Game mapRow(ResultSet rs, int rowNum) throws SQLException {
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

    @Override
    public void deleteGame(int id) {
        String sql = "DELETE FROM game WHERE id = ?";
        jdbcTemplate.update(sql, id);
        String deleteRelationsSql = "DELETE FROM game_developer WHERE game_id = ?";
        jdbcTemplate.update(deleteRelationsSql, id);
    }

    @Override
    public boolean existsByName(String name) {
        String sql = "SELECT COUNT(*) FROM game WHERE name = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, name);
        return count != null && count > 0;
    }

    @Override
    public List<Game> findByNameContainingIgnoreCase(String name) {
        String sql = "SELECT * FROM game WHERE LOWER(name) LIKE LOWER(CONCAT('%', ?, '%'))";
        return jdbcTemplate.query(sql, new GameRowMapper(), name);
    }

    @Override
    public List<Game> getGamesByIds(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return List.of();

        String placeholders = String.join(",", ids.stream().map(id -> "?").toArray(String[]::new));
        String sql = "SELECT * FROM game WHERE id IN (" + placeholders + ")";
        return jdbcTemplate.query(sql, ids.toArray(), new GameRowMapper());
    }

    @Override
    public List<Game> findGamesByDeveloperName(String developerName) {
        String sql = """
        SELECT g.* FROM game g
        JOIN game_developer gd ON g.id = gd.game_id
        JOIN developer d ON gd.developer_id = d.id
        WHERE LOWER(d.name) LIKE LOWER(CONCAT('%', ?, '%'))
    """;

        return jdbcTemplate.query(sql, new GameRowMapper(), developerName);
    }


}