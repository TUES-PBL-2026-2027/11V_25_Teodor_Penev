package bg.tues.logik.model;

import java.time.OffsetDateTime;
import java.util.UUID;

public record SubmissionResult(UUID attemptId, boolean correct, String explanation, OffsetDateTime attemptedAt) {
}
