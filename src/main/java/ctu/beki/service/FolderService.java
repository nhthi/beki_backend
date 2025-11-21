package ctu.beki.service;

import ctu.beki.models.Folder;
import ctu.beki.models.User;

import java.util.List;

public interface FolderService {
    Folder createFolder(Folder folder, User user);
    List<Folder> getUserFolders(User user);
    List<Folder> getPublicFolders();
    Folder updateFolder(Long id, Folder updatedFolder, User user);
    void deleteFolder(Long id, User user);
    Folder getFolderById(Long id);
}
