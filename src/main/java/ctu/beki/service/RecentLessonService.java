package ctu.beki.service;

import ctu.beki.dto.RecentLessonDTO;
import ctu.beki.models.RecentLesson;
import ctu.beki.models.User;

import java.util.List;

public interface RecentLessonService {
    public RecentLessonDTO recordLessonView(User user, Long lessonId);
    List<RecentLessonDTO> getRecentLessons(Long userId);
}
