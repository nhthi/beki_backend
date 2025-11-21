package ctu.beki.repository;

import ctu.beki.models.Folder;
import ctu.beki.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FolderRepository extends JpaRepository<Folder, Long> {

    List<Folder> findByUser(User user);
    List<Folder> findByIsPublicTrue();
}

