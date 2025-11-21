package ctu.beki.service.impl;


import ctu.beki.models.Folder;
import ctu.beki.models.User;
import ctu.beki.repository.FolderRepository;
import ctu.beki.service.FolderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FolderServiceImpl implements FolderService {

    private final FolderRepository folderRepository;

    @Override
    public Folder createFolder(Folder folder, User user) {
        folder.setUser(user);
        return folderRepository.save(folder);
    }

    @Override
    public List<Folder> getUserFolders(User user) {
        return folderRepository.findByUser(user);
    }

    @Override
    public List<Folder> getPublicFolders() {
        return folderRepository.findByIsPublicTrue();
    }

    @Override
    public Folder updateFolder(Long id, Folder updatedFolder, User user) {
        Folder folder = folderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Folder not found"));

        if (!folder.getUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your folder");
        }

        folder.setTitle(updatedFolder.getTitle());
        folder.setDescription(updatedFolder.getDescription());
        folder.setPublic(updatedFolder.isPublic());

        return folderRepository.save(folder);
    }

    @Override
    public void deleteFolder(Long id, User user) {
        Folder folder = folderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Folder not found"));

        if (!folder.getUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your folder");
        }

        folderRepository.delete(folder);
    }

    @Override
    public Folder getFolderById(Long id) {
        return folderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Folder not found"));
    }
}

