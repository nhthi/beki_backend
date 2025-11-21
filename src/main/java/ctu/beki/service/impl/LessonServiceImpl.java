package ctu.beki.service.impl;

import ctu.beki.dto.LessonRequest;
import ctu.beki.models.Folder;
import ctu.beki.models.Lesson;
import ctu.beki.models.User;
import ctu.beki.models.Word;
import ctu.beki.repository.FolderRepository;
import ctu.beki.repository.LessonRepository;
import ctu.beki.repository.UserRepository;
import ctu.beki.repository.WordRepository;
import ctu.beki.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final FolderRepository folderRepository;
    private final UserRepository userRepository;
    private final WordRepository wordRepository;
    @Override
    public Lesson createLesson(LessonRequest request) {
        System.out.println("request "+ request);
        Folder folder = folderRepository.findById(request.getFolderId())
                .orElseThrow(() -> new RuntimeException("Folder not found"));

        Lesson lesson = Lesson.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .folder(folder)
                .sourceLangCode(request.getSourceLangCode())
                .targetLangCode(request.getTargetLangCode())
                .build();
        Lesson newLesson = lessonRepository.save(lesson);
        // Gán danh sách Word
        newLesson.setWords(
                request.getWords().stream().map(w ->
                        Word.builder()
                                .original(w.getOriginal())
                                .meaning(w.getMeaning())
                                .translatedContext(w.getTranslatedContext())
                                .context(w.getContext())

                                .lesson(newLesson)
                                .build()
                ).collect(Collectors.toList())
        );

        return lessonRepository.save(newLesson);
    }

    @Override
    public List<Lesson> getLessonsByFolder(Long folderId, String userEmail) {
        Folder folder = folderRepository.findById(folderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Folder not found"));

        if (!folder.isPublic() && !folder.getUser().getEmail().equals(userEmail)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }

        return lessonRepository.findByFolderId(folderId);
    }

    @Override
    public Lesson getLessonById(Long id, String userEmail) {
        Lesson lesson = lessonRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found"));

        Folder folder = lesson.getFolder();
        if (!folder.isPublic() && !folder.getUser().getEmail().equals(userEmail)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }

        return lesson;
    }

    @Override
    public Lesson updateLesson(Long id, Lesson updatedLesson, String userEmail) {
        Lesson existing = getLessonById(id, userEmail);
        existing.setTitle(updatedLesson.getTitle());
        existing.setDescription(updatedLesson.getDescription());
        return lessonRepository.save(existing);
    }

    @Override
    public void deleteLesson(Long id, String userEmail) {
        Lesson lesson = getLessonById(id, userEmail);
        lessonRepository.delete(lesson);
    }
    @Override
    public Word addWordToLesson(Long lessonId, Word newWord) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found with ID: " + lessonId));

        // Gắn mối quan hệ hai chiều
        newWord.setLesson(lesson);
        Word savedWord = wordRepository.save(newWord);

        // Cập nhật lại danh sách trong Lesson (tuỳ chọn, để đồng bộ entity)
        lesson.getWords().add(savedWord);
        lessonRepository.save(lesson);

        return savedWord;
    }
    @Override
    public List<Lesson> getLessonsByUserEmail(String email) {
        return lessonRepository.findLessonsByUserEmail(email);
    }
}
