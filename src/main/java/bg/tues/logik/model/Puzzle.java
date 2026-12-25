package bg.tues.logik.model;

import java.time.LocalDate;
import java.util.UUID;

public record Puzzle(
        UUID id,
        LocalDate puzzleDate,
        String title,
        String question,
        String correctAnswer,
        String explanation,
        boolean published
) {
}
