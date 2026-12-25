package bg.tues.logik.repository;

import bg.tues.logik.model.Attempt;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.UUID;

@Repository
public class AttemptRepository {
    private final JdbcTemplate jdbc;

    public AttemptRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Attempt create(UUID playerId, UUID puzzleId, String submittedAnswer, boolean correct) {
        return jdbc.queryForObject(
                "INSERT INTO attempts (player_id, puzzle_id, submitted_answer, is_correct) " +
                        "VALUES (?, ?, ?, ?) RETURNING id, player_id, puzzle_id, submitted_answer, is_correct, attempted_at",
                (rs, rowNum) -> new Attempt(
                        rs.getObject("id", UUID.class),
                        rs.getObject("player_id", UUID.class),
                        rs.getObject("puzzle_id", UUID.class),
                        rs.getString("submitted_answer"),
                        rs.getBoolean("is_correct"),
                        rs.getObject("attempted_at", OffsetDateTime.class)
                ),
                playerId, puzzleId, submittedAnswer, correct
        );
    }
}
