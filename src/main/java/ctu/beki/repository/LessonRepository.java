package ctu.beki.repository;

import ctu.beki.models.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findByFolderId(Long folderId);
    @Query("SELECT l FROM Lesson l WHERE l.folder.user.email = :email")
    List<Lesson> findLessonsByUserEmail(@Param("email") String email);
}
