package ctu.beki.service.impl;

import ctu.beki.domain.SourceType;
import ctu.beki.dto.RecentLessonDTO;
import ctu.beki.models.Folder;
import ctu.beki.models.Lesson;
import ctu.beki.models.RecentLesson;
import ctu.beki.models.User;
import ctu.beki.repository.LessonRepository;
import ctu.beki.repository.RecentLessonRepository;
import ctu.beki.service.RecentLessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RecentLessonServiceImpl implements RecentLessonService {
    private final RecentLessonRepository recentLessonRepository;
    private final LessonRepository lessonRepository;

    @Override
    // ✅ Ghi nhận khi user xem bài học
    public RecentLessonDTO recordLessonView(User user, Long lessonId) {
        // Lấy thông tin user và lesson

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));

        // Xác định xem bài học có phải của chính user không
        Long lessonOwnerId = lesson.getFolder().getUser().getId();
        RecentLessonDTO dto = RecentLessonDTO.builder()
                .lessonId(lesson.getId())
                .title(lesson.getTitle())
                .description(lesson.getDescription())
                .author(lesson.getFolder().getUser().getName())
                .viewedAt(LocalDateTime.now())
                .build();
        boolean isOwnLesson = lessonOwnerId.equals(user.getId());

        // Tìm record đã tồn tại
        Optional<RecentLesson> existing = recentLessonRepository.findByUserAndLesson(user, lesson);

        if (existing.isPresent()) {
            // Nếu đã có, cập nhật thời gian xem lại
            RecentLesson rl = existing.get();
            rl.setViewedAt(LocalDateTime.now());
            recentLessonRepository.save(rl);
        } else {
            // Nếu chưa có, tạo mới
            RecentLesson rl = RecentLesson.builder()
                    .user(user)
                    .lesson(lesson)
                    .viewedAt(LocalDateTime.now())
                    .build();
            recentLessonRepository.save(rl);
        }
        return dto;
    }

    // ✅ Lấy danh sách 10 bài học gần đây nhất
    @Override
    public List<RecentLessonDTO> getRecentLessons(Long userId) {
        List<RecentLesson> recents = recentLessonRepository.findTop10ByUserIdWithLesson(userId);

        return recents.stream()
                .map(r -> RecentLessonDTO.builder()
                        .lessonId(r.getLesson().getId())
                        .title(r.getLesson().getTitle())
                        .description(r.getLesson().getDescription())
                        .author(r.getLesson().getFolder().getUser().getName())
                        .viewedAt(r.getViewedAt())
                        .build())
                .toList();
    }
}
