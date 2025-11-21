package ctu.beki.service;

import ctu.beki.dto.WordRequest;
import ctu.beki.models.Word;
import java.util.List;

public interface WordService {
    Word createWord(Long lessonId, Word word, String userEmail);
    List<Word> getWordsByLesson(Long lessonId, String userEmail);
    Word getWordById(Long id, String userEmail);
    Word updateWord(Long id, Word updatedWord, String userEmail);
    void deleteWord(Long id, String userEmail);
    public List<Word> createWordsBulk(Long lessonId, List<WordRequest> words);
}
