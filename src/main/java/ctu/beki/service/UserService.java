package ctu.beki.service;

import ctu.beki.domain.USER_ROLE;
import ctu.beki.models.User;

import java.util.List;

public interface UserService {
    public User findUserByJwtToken(String jwtToken) throws Exception;
    public User findUserByEmail(String email) throws Exception;
    public List<User> findUserByRole(USER_ROLE role);

    public User updateUser(String jwt,User user) throws Exception;
}