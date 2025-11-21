package ctu.beki.controllers;


import ctu.beki.models.Folder;
import ctu.beki.models.User;
import ctu.beki.service.FolderService;
import ctu.beki.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/folders")
@RequiredArgsConstructor
public class FolderController {

    private final FolderService folderService;
    private final UserService userService;

    // 🟢 Tạo folder mới
    @PostMapping
    public ResponseEntity<Folder> createFolder(@RequestBody Folder folder, Principal principal) throws Exception {
        System.out.println(principal.getName());
        User user = userService.findUserByEmail(principal.getName());
        Folder saved = folderService.createFolder(folder, user);
        return ResponseEntity.ok(saved);
    }

    // 🟢 Lấy folder của user đang đăng nhập
    @GetMapping("/me")
    public ResponseEntity<List<Folder>> getMyFolders(Principal principal) throws Exception {
        System.out.println(principal.getName());
        User user = userService.findUserByEmail(principal.getName());
        return ResponseEntity.ok(folderService.getUserFolders(user));
    }

    // 🟢 Lấy tất cả folder public
    @GetMapping("/public")
    public ResponseEntity<List<Folder>> getPublicFolders() {
        return ResponseEntity.ok(folderService.getPublicFolders());
    }

    // 🟢 Sửa folder
    @PutMapping("/{id}")
    public ResponseEntity<Folder> updateFolder(@PathVariable Long id, @RequestBody Folder folder, Principal principal) throws Exception {
        User user = userService.findUserByEmail(principal.getName());
        return ResponseEntity.ok(folderService.updateFolder(id, folder, user));
    }

    // 🟢 Xoá folder
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFolder(@PathVariable Long id, Principal principal) throws Exception {
        User user = userService.findUserByEmail(principal.getName());
        folderService.deleteFolder(id, user);
        return ResponseEntity.noContent().build();
    }

    // 🟢 Lấy chi tiết folder
    @GetMapping("/{id}")
    public ResponseEntity<Folder> getFolderById(@PathVariable Long id) {
        return ResponseEntity.ok(folderService.getFolderById(id));
    }
}
