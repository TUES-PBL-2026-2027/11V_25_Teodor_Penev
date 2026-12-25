package bg.tues.logik.model;

import java.time.OffsetDateTime;
import java.util.UUID;

public record Player(UUID id, String username, OffsetDateTime createdAt) {
}
