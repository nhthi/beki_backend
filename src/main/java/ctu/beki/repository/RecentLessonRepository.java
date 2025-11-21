package ctu.beki.repository;

import ctu.beki.models.Lesson;
import ctu.beki.models.RecentLesson;
import ctu.beki.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecentLessonRepository extends JpaRepository<RecentLesson, Long> {
    Optional<RecentLesson> findByUserAndLesson(User user, Lesson lesson);

    List<RecentLesson> findTop10ByUserIdOrderByViewedAtDesc(Long userId);

    @Query("""
        SELECT r FROM RecentLesson r
        JOIN FETCH r.lesson l
        JOIN FETCH l.folder f
        JOIN FETCH f.user u
        WHERE r.user.id = :userId
        ORDER BY r.viewedAt DESC
            limit 10
    """)
    List<RecentLesson> findTop10ByUserIdWithLesson(@Param("userId") Long userId);
}
