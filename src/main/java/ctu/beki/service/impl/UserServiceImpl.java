package ctu.beki.service.impl;

import ctu.beki.config.JwtProvider;
import ctu.beki.domain.USER_ROLE;
import ctu.beki.models.User;
import ctu.beki.repository.UserRepository;
import ctu.beki.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;


    @Override
    public User findUserByJwtToken(String jwtToken) throws Exception {
        String email = jwtProvider.getEmailFromJwtToken(jwtToken);
        return this.findUserByEmail(email);
    }

    @Override
    public User findUserByEmail(String email) throws Exception {
        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new Exception("user not found with email - " + email);
        }

        return user;
    }

    @Override
    public List<User> findUserByRole(USER_ROLE role) {
        return userRepository.findByRole(role);
    }


    @Override
    public User updateUser(String jwt, User user) throws Exception {
        // 1️⃣ Kiểm tra user tồn tại trong DB
        User existingUser = findUserByJwtToken(jwt);


        // 2️⃣ Cập nhật các trường cho phép chỉnh sửa
        existingUser.setName(user.getName());

        // 3️⃣ Lưu lại vào DB
        return userRepository.save(existingUser);
    }
}

