package ctu.beki.service.impl;

import ctu.beki.domain.USER_ROLE;
import ctu.beki.models.User;
import ctu.beki.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Tìm user theo email
        User user = userRepository.findByEmail(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with email: " + username);
        }

        // Trả về UserDetails cho Spring Security
        return buildUserDetails(user);
    }

    private UserDetails buildUserDetails(User user) {
        USER_ROLE role = user.getRole() != null ? user.getRole() : USER_ROLE.ROLE_USER;

        List<GrantedAuthority> authorities =
                Collections.singletonList(new SimpleGrantedAuthority(role.name()));

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),   // ✅ Dùng password thật trong DB
                authorities
        );
    }
}
