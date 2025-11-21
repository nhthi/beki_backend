package ctu.beki.service;

import ctu.beki.dto.LessonRequest;
import ctu.beki.models.Lesson;
import ctu.beki.models.Word;

import java.util.List;

public interface LessonService {
    Lesson createLesson(LessonRequest request);
    List<Lesson> getLessonsByFolder(Long folderId, String userEmail);
    Lesson getLessonById(Long id, String userEmail);
    Lesson updateLesson(Long id, Lesson updatedLesson, String userEmail);
    void deleteLesson(Long id, String userEmail);
    public Word addWordToLesson(Long lessonId, Word newWord);

    public List<Lesson> getLessonsByUserEmail(String email) ;
}