package ctu.beki.service;

import ctu.beki.models.Progress;
import java.util.List;

public interface ProgressService {
    Progress updateProgress(Long wordId, String email, boolean isCorrect);
    List<Progress> getUserProgress(String email);
    List<Progress> getWordsToReview(String email);

}
