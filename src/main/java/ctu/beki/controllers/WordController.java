package ctu.beki.controllers;

import ctu.beki.dto.WordExtentionRequest;
import ctu.beki.dto.WordRequest;
import ctu.beki.models.Word;
import ctu.beki.service.WordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/words")
@RequiredArgsConstructor
public class WordController {

    private final WordService wordService;

    @PostMapping("/bulk/{lessonId}")
    public ResponseEntity<?> createWordsBulk(
            @PathVariable Long lessonId,
            @RequestBody List<WordRequest> words) {

        List<Word> createdWords = wordService.createWordsBulk(lessonId, words);
        return ResponseEntity.ok(createdWords);
    }

    @PostMapping("/{lessonId}")
    public Word createWord(
            @PathVariable Long lessonId,
            @RequestBody Word word,
            Principal principal) {
        return wordService.createWord(lessonId, word, principal.getName());
    }

    @PostMapping("/extention")
    public Word AddWordFromExtention( @RequestBody WordExtentionRequest word
            ) {
        return wordService.createWord(word.getLessonId(), word.getWord(), word.getEmail());
    }

    @GetMapping("/lesson/{lessonId}")
    public List<Word> getWordsByLesson(
            @PathVariable Long lessonId,
            Principal principal) {
        return wordService.getWordsByLesson(lessonId, principal.getName());
    }

    @GetMapping("/{id}")
    public Word getWordById(@PathVariable Long id, Principal principal) {
        return wordService.getWordById(id, principal.getName());
    }

    @PutMapping("/{id}")
    public Word updateWord(
            @PathVariable Long id,
            @RequestBody Word updatedWord,
            Principal principal) {
        return wordService.updateWord(id, updatedWord, principal.getName());
    }

    @DeleteMapping("/{id}")
    public void deleteWord(@PathVariable Long id, Principal principal) {
        wordService.deleteWord(id, principal.getName());
    }
}
