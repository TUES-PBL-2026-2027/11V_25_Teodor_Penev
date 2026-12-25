package bg.tues.logik.model;

import java.time.OffsetDateTime;
import java.util.UUID;

public record Attempt(
        UUID id,
        UUID playerId,
        UUID puzzleId,
        String submittedAnswer,
        boolean correct,
        OffsetDateTime attemptedAt
) {
}
