package be.kdg.programming3.mycompany.repository.JDBC;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.domain.Game;
import be.kdg.programming3.mycompany.repository.DeveloperRepository;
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
public class DeveloperJdbcRepository implements DeveloperRepository {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public DeveloperJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        String sql = "SELECT * FROM Developer";
        return jdbcTemplate.query(sql, new DeveloperRowMapper());
    }

    @Override
    public void addDeveloper(Developer developer) {
        String sql = "INSERT INTO developer (name, founded_year, country, image_name) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, developer.getName(), developer.getFoundedYear(), developer.getCountry(), developer.getImageName());
    }

    public void addDeveloperToGame(int developerId, int gameId) {
        String sql = "INSERT INTO game_developer (developer_id, game_id) VALUES (?, ?)";
        jdbcTemplate.update(sql, developerId, gameId);
    }

    @Override
    public void deleteDeveloper(int id) {
        String sql = "DELETE FROM developer WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    public List<Game> getGamesByDeveloperId(int developerId) {
        String sql = "SELECT g.* FROM game g INNER JOIN game_developer gd ON g.id = gd.game_id WHERE gd.developer_id = ? ";
        return jdbcTemplate.query(sql, new GameJdbcRepository.GameRowMapper(), developerId);
    }

    public static class DeveloperRowMapper implements RowMapper<Developer> {
        @Override
        public Developer mapRow(ResultSet rs, int rowNum) throws SQLException {
            Developer developer = new Developer();
            developer.setId(rs.getInt("id"));
            developer.setName(rs.getString("name"));
            developer.setFoundedYear(rs.getInt("founded_year"));
            developer.setCountry(rs.getString("country"));
            developer.setImageName(rs.getString("image_name"));
            return developer;
        }
    }

    @Override
    public Developer getDeveloperById(int id) {
        String sql = "SELECT * FROM developer WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new DeveloperRowMapper(), id);
    }

    @Override
    public List<Developer> findByCountryContainingIgnoreCase(String country) {
        String sql = "SELECT * FROM developer WHERE LOWER(country) LIKE LOWER(CONCAT('%', ?, '%'))";
        return jdbcTemplate.query(sql, new DeveloperRowMapper(), country);
    }

    @Override
    public List<Developer> getDevelopersByIds(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return List.of();

        // Create placeholders like (?, ?, ?)
        String placeholders = String.join(",", ids.stream().map(id -> "?").toList());

        String sql = "SELECT * FROM developer WHERE id IN (" + placeholders + ")";
        return jdbcTemplate.query(sql, new DeveloperRowMapper(), ids.toArray());
    }


}