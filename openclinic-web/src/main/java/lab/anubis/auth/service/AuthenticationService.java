package lab.anubis.auth.service;

import lab.anubis.user.dto.LoginRequest;
import lab.anubis.user.dto.LoginResponse;

public interface AuthenticationService {
    LoginResponse login(final LoginRequest request);
}
