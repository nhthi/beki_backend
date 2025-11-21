package ctu.beki.service.impl;

import ctu.beki.models.Progress;
import ctu.beki.models.User;
import ctu.beki.models.Word;
import ctu.beki.repository.ProgressRepository;
import ctu.beki.repository.UserRepository;
import ctu.beki.repository.WordRepository;
import ctu.beki.service.ProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProgressServiceImpl implements ProgressService {

    private final ProgressRepository progressRepository;
    private final UserRepository userRepository;
    private final WordRepository wordRepository;

    @Override
    public Progress updateProgress(Long wordId, String email, boolean isCorrect) {
        User user = userRepository.findByEmail(email);
        Word word = wordRepository.findById(wordId)
                .orElseThrow(() -> new RuntimeException("Word not found"));

        Progress progress = progressRepository.findByUserAndWord(user, word)
                .orElse(Progress.builder()
                        .user(user)
                        .word(word)
                        .isLearned(false)
                        .correctCount(0)
                        .wrongCount(0)
                        .build());

        if (isCorrect) {
            progress.setCorrectCount(progress.getCorrectCount() + 1);
        } else {
            progress.setWrongCount(progress.getWrongCount() + 1);
        }

        progress.setLearned(true);
        progress.setLastReviewedAt(LocalDateTime.now());

        return progressRepository.save(progress);
    }

    @Override
    public List<Progress> getUserProgress(String email) {
        User user = userRepository.findByEmail(email);
        return progressRepository.findByUser(user);
    }

    @Override
    public List<Progress> getWordsToReview(String email) {
        User user = userRepository.findByEmail(email);
        List<Progress> allProgress = progressRepository.findByUser(user);

        LocalDateTime threeDaysAgo = LocalDateTime.now().minusDays(3);

        // Lọc các từ sai nhiều hoặc lâu chưa ôn
        return allProgress.stream()
                .filter(p ->
                        p.getWrongCount() >= 2 ||
                                (p.getLastReviewedAt() != null && p.getLastReviewedAt().isBefore(threeDaysAgo))
                )
                .toList();
    }

}
