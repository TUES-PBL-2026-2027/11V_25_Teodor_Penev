package bg.tues.logik.repository;

import bg.tues.logik.model.Player;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.List;
import java.util.Optional;

@Repository
public class PlayerRepository {
    private final JdbcTemplate jdbc;

    public PlayerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Optional<Player> findByUsername(String username) {
        List<Player> players = jdbc.query(
                "SELECT id, username, created_at FROM players WHERE username = ?",
                (rs, rowNum) -> new Player(
                        rs.getObject("id", UUID.class),
                        rs.getString("username"),
                        rs.getObject("created_at", OffsetDateTime.class)
                ),
                username
        );
        return players.stream().findFirst();
    }

    public Player create(String username) {
        return jdbc.queryForObject(
                "INSERT INTO players (username) VALUES (?) RETURNING id, username, created_at",
                (rs, rowNum) -> new Player(
                        rs.getObject("id", UUID.class),
                        rs.getString("username"),
                        rs.getObject("created_at", OffsetDateTime.class)
                ),
                username
        );
    }
}
