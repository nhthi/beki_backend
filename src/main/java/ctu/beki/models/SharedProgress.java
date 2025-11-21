package ctu.beki.models;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "shared_progress")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SharedProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Người đang học
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    // Từ đang học
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "word_id")
    private Word word;

    private boolean isLearned;
    private int correctCount;
    private int wrongCount;

    private LocalDateTime lastReviewedAt;
}
