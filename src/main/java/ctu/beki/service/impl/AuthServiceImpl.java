package ctu.beki.service.impl;

import ctu.beki.config.JwtProvider;
import ctu.beki.domain.USER_ROLE;
import ctu.beki.models.User;
import ctu.beki.repository.UserRepository;
import ctu.beki.requests.LoginRequest;
import ctu.beki.requests.SignupRequest;
import ctu.beki.responses.AuthResponse;
import ctu.beki.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;
    private final CustomUserServiceImpl customUserServiceImpl;

    @Override
    public String createUser(SignupRequest req) {
        if (userRepository.findByEmail(req.getEmail()) != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }

        User newUser = User.builder()
                .email(req.getEmail())
                .name(req.getName())
                .role(USER_ROLE.ROLE_USER)
                .password(passwordEncoder.encode(req.getPassword()))
                .build();

        userRepository.save(newUser);

        // Tạo Authentication và JWT
        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(USER_ROLE.ROLE_USER.toString()));
        Authentication auth = new UsernamePasswordAuthenticationToken(newUser.getEmail(), null, authorities);

        SecurityContextHolder.getContext().setAuthentication(auth);
        return jwtProvider.generateToken(auth);
    }

    @Override
    public AuthResponse signing(LoginRequest req) {
        String email = req.getEmail();
        String password = req.getPassword();

        // Xác thực
        Authentication authentication = authenticate(email, password);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Sinh token
        String token = jwtProvider.generateToken(authentication);

        // Chuẩn bị response
        String roleName = authentication.getAuthorities().iterator().next().getAuthority();

        return AuthResponse.builder()
                .jwt(token)
                .message("Login success")
                .role(USER_ROLE.valueOf(roleName))
                .build();
    }

    private Authentication authenticate(String username, String password) {
        UserDetails userDetails = customUserServiceImpl.loadUserByUsername(username);

        if (userDetails == null) {
            throw new BadCredentialsException("Invalid username");
        }

        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("Invalid password");
        }

        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
    }
}


