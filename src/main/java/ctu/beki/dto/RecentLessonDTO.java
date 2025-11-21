package ctu.beki.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RecentLessonDTO {
    private Long lessonId;
    private String title;
    private String description;
    private String author;
    private LocalDateTime viewedAt;
}