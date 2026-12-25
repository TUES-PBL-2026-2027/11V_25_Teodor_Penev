package bg.tues.logik.repository;

import bg.tues.logik.model.Clue;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class ClueRepository {
    private final JdbcTemplate jdbc;

    public ClueRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Clue> findByPuzzleId(UUID puzzleId) {
        return jdbc.query(
                "SELECT id, puzzle_id, title, clue_type, content, asset_url, position " +
                        "FROM clues WHERE puzzle_id = ? ORDER BY position",
                (rs, rowNum) -> new Clue(
                        rs.getObject("id", UUID.class),
                        rs.getObject("puzzle_id", UUID.class),
                        rs.getString("title"),
                        rs.getString("clue_type"),
                        rs.getString("content"),
                        rs.getString("asset_url"),
                        rs.getInt("position")
                ),
                puzzleId
        );
    }
}
