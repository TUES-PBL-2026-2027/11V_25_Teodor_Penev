package bg.tues.logik.repository;

import bg.tues.logik.model.Puzzle;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class PuzzleRepository {
    private final JdbcTemplate jdbc;

    public PuzzleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Optional<Puzzle> findPublishedByDate(LocalDate date) {
        List<Puzzle> puzzles = jdbc.query(
                "SELECT id, puzzle_date, title, question, correct_answer, explanation, published " +
                        "FROM puzzles WHERE puzzle_date = ? AND published = TRUE",
                (rs, rowNum) -> new Puzzle(
                        rs.getObject("id", java.util.UUID.class),
                        rs.getObject("puzzle_date", LocalDate.class),
                        rs.getString("title"),
                        rs.getString("question"),
                        rs.getString("correct_answer"),
                        rs.getString("explanation"),
                        rs.getBoolean("published")
                ),
                date
        );
        return puzzles.stream().findFirst();
    }
}
