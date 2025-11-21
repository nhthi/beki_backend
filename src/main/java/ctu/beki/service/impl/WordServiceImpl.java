package ctu.beki.service.impl;

import ctu.beki.dto.WordRequest;
import ctu.beki.models.*;
import ctu.beki.repository.*;
import ctu.beki.service.WordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WordServiceImpl implements WordService {

    private final WordRepository wordRepository;
    private final LessonRepository lessonRepository;

    @Override
    public Word createWord(Long lessonId, Word word, String userEmail) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found"));

        Folder folder = lesson.getFolder();
        if (!folder.getUser().getEmail().equals(userEmail)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not own this folder");
        }

        word.setLesson(lesson);
        return wordRepository.save(word);
    }

    @Override
    public List<Word> getWordsByLesson(Long lessonId, String userEmail) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found"));

        Folder folder = lesson.getFolder();
        if (!folder.isPublic() && !folder.getUser().getEmail().equals(userEmail)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }

        return wordRepository.findByLessonId(lessonId);
    }

    @Override
    public Word getWordById(Long id, String userEmail) {
        Word word = wordRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Word not found"));

        Folder folder = word.getLesson().getFolder();
        if (!folder.isPublic() && !folder.getUser().getEmail().equals(userEmail)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }

        return word;
    }

    @Override
    public Word updateWord(Long id, Word updatedWord, String userEmail) {
        Word existing = getWordById(id, userEmail);
        existing.setOriginal(updatedWord.getOriginal());
        existing.setMeaning(updatedWord.getMeaning());
        return wordRepository.save(existing);
    }

    @Override
    public void deleteWord(Long id, String userEmail) {
        Word word = getWordById(id, userEmail);
        Folder folder = word.getLesson().getFolder();
        if (!folder.getUser().getEmail().equals(userEmail)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You cannot delete this word");
        }
        wordRepository.delete(word);
    }

    @Override
    public List<Word> createWordsBulk(Long lessonId, List<WordRequest> words) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));

        List<Word> wordEntities = words.stream()
                .map(req -> Word.builder()
                        .original(req.getOriginal())
                        .meaning(req.getMeaning())
                        .context(req.getContext())
                        .translatedContext(req.getTranslatedContext())
                        .lesson(lesson)

                        .build())
                .toList();

        return wordRepository.saveAll(wordEntities);
    }
}
