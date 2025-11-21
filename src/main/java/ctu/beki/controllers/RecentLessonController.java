package ctu.beki.controllers;

import ctu.beki.dto.RecentLessonDTO;
import ctu.beki.models.RecentLesson;
import ctu.beki.models.User;
import ctu.beki.service.RecentLessonService;
import ctu.beki.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/recent-lessons")
@RequiredArgsConstructor
public class RecentLessonController {

    private final RecentLessonService recentLessonService;
    private final UserService userService;

    // ✅ Ghi nhận khi người dùng xem một bài học
    @PostMapping("/{lessonId}")
    public ResponseEntity<RecentLessonDTO> addRecentLesson(
            @PathVariable Long lessonId,
            @RequestHeader("Authorization") String jwt
    ) throws Exception {
        User user = userService.findUserByJwtToken(jwt);
        RecentLessonDTO dto =recentLessonService.recordLessonView(user, lessonId);
        return ResponseEntity.ok(dto);
    }

    // ✅ Lấy danh sách bài học gần đây của người dùng
    @GetMapping
    public ResponseEntity<List<RecentLessonDTO>> getRecentLessons(
            @RequestHeader("Authorization") String jwt
    ) throws Exception {
        User user = userService.findUserByJwtToken(jwt);
        List<RecentLessonDTO> lessons = recentLessonService.getRecentLessons(user.getId());
        return ResponseEntity.ok(lessons);
    }
}
