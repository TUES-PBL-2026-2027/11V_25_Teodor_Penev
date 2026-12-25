package bg.tues.logik.exception;

import java.time.LocalDate;

public class PuzzleNotFoundException extends RuntimeException {
    public PuzzleNotFoundException(LocalDate date) {
        super("No published puzzle for " + date);
    }
}
