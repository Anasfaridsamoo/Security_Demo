package com.security.demo.Authentication.Controller;

import com.security.demo.Authentication.Dto.request.LoginRequest;
import com.security.demo.Authentication.Dto.request.refreshTokenRequest;
import com.security.demo.Authentication.Dto.response.LoginResponse;
import com.security.demo.Authentication.Dto.response.signUpResponse;
import com.security.demo.Authentication.Service.AuthService;
import com.security.demo.Authentication.Service.UserDetail;
import com.security.demo.Authentication.Service.refreshTokenService;
import com.security.demo.Entity.refreshToken;
import com.security.demo.Util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final refreshTokenService refreshTokenService;
    private final AuthUtil authUtil;

    @PostMapping("/login")
    ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @PostMapping("/signup")
    ResponseEntity<signUpResponse> signup(@RequestBody LoginRequest signupRequest) {
        return ResponseEntity.ok(authService.signup(signupRequest));
    }

    @PostMapping("/refresh")
    ResponseEntity<LoginResponse> refreshToken(@RequestBody refreshTokenRequest refreshTokenRequest) {
        refreshToken refreshTokens = refreshTokenService.verifyExpiration(refreshTokenRequest.getRefreshToken());
        UserDetail user = new UserDetail(refreshTokens.getUser());
        refreshToken newRefreshToken = refreshTokenService.createRefreshToken(user.getEmail());

        String token = authUtil.generateAccessToken(user);
        return ResponseEntity.ok(new LoginResponse(token, newRefreshToken.getRefreshToken(), user.getId()));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            @RequestBody(required = false) refreshTokenRequest request) {

        if (request != null) {
            refreshTokenService.revokeRefreshToken(request.getRefreshToken());
        }

        return ResponseEntity.noContent().build();
    }
}
