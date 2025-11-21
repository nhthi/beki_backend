package ctu.beki.repository;

import ctu.beki.models.Progress;
import ctu.beki.models.User;
import ctu.beki.models.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProgressRepository extends JpaRepository<Progress, Long> {
    Optional<Progress> findByUserAndWord(User user, Word word);
    List<Progress> findByUser(User user);
}