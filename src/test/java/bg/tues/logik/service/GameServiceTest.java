package bg.tues.logik.service;

import bg.tues.logik.model.Attempt;
import bg.tues.logik.model.Player;
import bg.tues.logik.model.Puzzle;
import bg.tues.logik.model.SubmissionResult;
import bg.tues.logik.repository.AttemptRepository;
import bg.tues.logik.repository.ClueRepository;
import bg.tues.logik.repository.PlayerRepository;
import bg.tues.logik.repository.PuzzleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class GameServiceTest {
    private final PlayerRepository players = mock(PlayerRepository.class);
    private final PuzzleRepository puzzles = mock(PuzzleRepository.class);
    private final ClueRepository clues = mock(ClueRepository.class);
    private final AttemptRepository attempts = mock(AttemptRepository.class);
    private GameService game;

    @BeforeEach
    void setUp() {
        game = new GameService(players, puzzles, clues, attempts);
    }

    @Test
    void acceptsAnswerIgnoringCaseAndOuterSpaces() {
        LocalDate date = LocalDate.of(2026, 12, 25);
        UUID playerId = UUID.randomUUID();
        UUID puzzleId = UUID.randomUUID();
        UUID attemptId = UUID.randomUUID();
        Player player = new Player(playerId, "Teo", OffsetDateTime.now());
        Puzzle puzzle = new Puzzle(puzzleId, date, "Test", "Question", "Blue Door", "Solved", true);

        when(puzzles.findPublishedByDate(date)).thenReturn(Optional.of(puzzle));
        when(players.findByUsername("Teo")).thenReturn(Optional.of(player));
        when(attempts.create(playerId, puzzleId, "blue door", true))
                .thenReturn(new Attempt(attemptId, playerId, puzzleId, "blue door", true, OffsetDateTime.now()));

        SubmissionResult result = game.submitAnswer(" Teo ", date, " blue door ");

        assertTrue(result.correct());
        assertEquals("Solved", result.explanation());
        assertEquals(attemptId, result.attemptId());
        verify(attempts).create(playerId, puzzleId, "blue door", true);
    }

    @Test
    void doesNotRevealExplanationForWrongAnswer() {
        LocalDate date = LocalDate.of(2026, 12, 25);
        UUID playerId = UUID.randomUUID();
        UUID puzzleId = UUID.randomUUID();
        Player player = new Player(playerId, "Teo", OffsetDateTime.now());
        Puzzle puzzle = new Puzzle(puzzleId, date, "Test", "Question", "Blue Door", "Solved", true);

        when(puzzles.findPublishedByDate(date)).thenReturn(Optional.of(puzzle));
        when(players.findByUsername("Teo")).thenReturn(Optional.of(player));
        when(attempts.create(playerId, puzzleId, "red door", false))
                .thenReturn(new Attempt(UUID.randomUUID(), playerId, puzzleId, "red door", false, OffsetDateTime.now()));

        SubmissionResult result = game.submitAnswer("Teo", date, "red door");

        assertFalse(result.correct());
        assertNull(result.explanation());
    }
}
