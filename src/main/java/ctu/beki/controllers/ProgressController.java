package ctu.beki.controllers;

import ctu.beki.models.Progress;
import ctu.beki.service.ProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/progress")
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    @PostMapping("/update/{wordId}")
    public ResponseEntity<Progress> updateProgress(
            @PathVariable Long wordId,
            @RequestParam boolean isCorrect,
            Principal principal) {

        Progress progress = progressService.updateProgress(wordId, principal.getName(), isCorrect);
        return ResponseEntity.ok(progress);
    }

    @GetMapping
    public List<Progress> getUserProgress(Principal principal) {
        return progressService.getUserProgress(principal.getName());
    }

    @GetMapping("/review")
    public List<Progress> getWordsToReview(Principal principal) {
        return progressService.getWordsToReview(principal.getName());
    }
}
