package ctu.beki.controllers;

import ctu.beki.dto.LessonRequest;
import ctu.beki.models.Lesson;
import ctu.beki.models.Word;
import ctu.beki.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;

    @PostMapping
    public Lesson createLesson(
           @RequestBody LessonRequest req,
            Principal principal) {
        return lessonService.createLesson(req);
    }

    @GetMapping("/folder/{folderId}")
    public List<Lesson> getLessonsByFolder(
            @PathVariable Long folderId,
            Principal principal) {
        return lessonService.getLessonsByFolder(folderId, principal.getName());
    }

    @GetMapping("/user")
    public List<Lesson> getLessonsByUserEmail(@RequestParam String userEmail) {
        return lessonService.getLessonsByUserEmail(userEmail);
    }

    @GetMapping("/{id}")
    public Lesson getLessonById(@PathVariable Long id, Principal principal) {
        return lessonService.getLessonById(id, principal.getName());
    }

    @PutMapping("/{id}")
    public Lesson updateLesson(
            @PathVariable Long id,
            @RequestBody Lesson updatedLesson,
            Principal principal) {
        return lessonService.updateLesson(id, updatedLesson, principal.getName());
    }

    @DeleteMapping("/{id}")
    public void deleteLesson(@PathVariable Long id, Principal principal) {
        lessonService.deleteLesson(id, principal.getName());
    }

    @PostMapping("/{lessonId}/words")
    public ResponseEntity<Word> addWordToLesson(
            @PathVariable Long lessonId,
            @RequestBody Word newWord
    ) {
        Word saved = lessonService.addWordToLesson(lessonId, newWord);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
