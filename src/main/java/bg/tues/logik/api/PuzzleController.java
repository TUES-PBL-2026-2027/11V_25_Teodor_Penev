package bg.tues.logik.api;

import bg.tues.logik.model.DailyPuzzle;
import bg.tues.logik.model.SubmissionResult;
import bg.tues.logik.service.GameService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/puzzles")
public class PuzzleController {
    private final GameService game;

    public PuzzleController(GameService game) {
        this.game = game;
    }

    @GetMapping("/{date}")
    public DailyPuzzle getPuzzle(@PathVariable LocalDate date) {
        return game.getPuzzle(date);
    }

    @PostMapping("/{date}/attempts")
    public SubmissionResult submitAnswer(
            @PathVariable LocalDate date,
            @RequestBody SubmitAnswerRequest request
    ) {
        return game.submitAnswer(request.username(), date, request.answer());
    }
}
