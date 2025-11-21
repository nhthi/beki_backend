package ctu.beki.service;

import ctu.beki.requests.LoginRequest;
import ctu.beki.requests.SignupRequest;
import ctu.beki.responses.AuthResponse;

public interface AuthService {
    String createUser(SignupRequest req) throws Exception;


    AuthResponse signing(LoginRequest req);
}
