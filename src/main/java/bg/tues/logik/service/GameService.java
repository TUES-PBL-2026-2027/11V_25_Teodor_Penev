package bg.tues.logik.service;

import bg.tues.logik.exception.PuzzleNotFoundException;
import bg.tues.logik.model.Attempt;
import bg.tues.logik.model.DailyPuzzle;
import bg.tues.logik.model.Player;
import bg.tues.logik.model.Puzzle;
import bg.tues.logik.model.SubmissionResult;
import bg.tues.logik.repository.AttemptRepository;
import bg.tues.logik.repository.ClueRepository;
import bg.tues.logik.repository.PlayerRepository;
import bg.tues.logik.repository.PuzzleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class GameService {
    private final PlayerRepository players;
    private final PuzzleRepository puzzles;
    private final ClueRepository clues;
    private final AttemptRepository attempts;

    public GameService(
            PlayerRepository players,
            PuzzleRepository puzzles,
            ClueRepository clues,
            AttemptRepository attempts
    ) {
        this.players = players;
        this.puzzles = puzzles;
        this.clues = clues;
        this.attempts = attempts;
    }

    public DailyPuzzle getPuzzle(LocalDate date) {
        Puzzle puzzle = findPublishedPuzzle(date);
        return new DailyPuzzle(
                puzzle.id(),
                puzzle.puzzleDate(),
                puzzle.title(),
                puzzle.question(),
                clues.findByPuzzleId(puzzle.id())
        );
    }

    @Transactional
    public SubmissionResult submitAnswer(String username, LocalDate date, String submittedAnswer) {
        String cleanUsername = requireText(username, "Username").strip();
        if (cleanUsername.length() > 50) {
            throw new IllegalArgumentException("Username must be at most 50 characters");
        }
        String cleanAnswer = requireText(submittedAnswer, "Answer").strip();
        Puzzle puzzle = findPublishedPuzzle(date);
        Player player = players.findByUsername(cleanUsername)
                .orElseGet(() -> players.create(cleanUsername));
        boolean correct = cleanAnswer.equalsIgnoreCase(puzzle.correctAnswer().strip());
        Attempt attempt = attempts.create(player.id(), puzzle.id(), cleanAnswer, correct);

        return new SubmissionResult(
                attempt.id(),
                correct,
                correct ? puzzle.explanation() : null,
                attempt.attemptedAt()
        );
    }

    private Puzzle findPublishedPuzzle(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date is required");
        }
        return puzzles.findPublishedByDate(date).orElseThrow(() -> new PuzzleNotFoundException(date));
    }

    private String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value;
    }
}
