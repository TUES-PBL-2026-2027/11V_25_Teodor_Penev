package bg.tues.logik.model;

import java.util.UUID;

public record Clue(
        UUID id,
        UUID puzzleId,
        String title,
        String clueType,
        String content,
        String assetUrl,
        int position
) {
}
