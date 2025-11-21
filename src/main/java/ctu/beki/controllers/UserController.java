package ctu.beki.controllers;

import ctu.beki.domain.USER_ROLE;
import ctu.beki.models.User;
import ctu.beki.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/admin/users")
    public ResponseEntity<List<User>> findAllCustomer(@RequestParam USER_ROLE role) {
        return new ResponseEntity<>(userService.findUserByRole(role), HttpStatus.OK);
    }

    @GetMapping("/users/profile")
    public ResponseEntity<User> loginHandler(@RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUserByJwtToken(jwt);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/users/profile")
    public ResponseEntity<User> updateProfile(@RequestHeader("Authorization") String jwt, @RequestBody User updateUser) throws Exception {
        User updatedUser = userService.updateUser(jwt, updateUser);
        return ResponseEntity.ok(updatedUser);
    }
}
