package com.security.demo.Authentication.Service;

import com.security.demo.Aspect.TrackExecution;
import com.security.demo.Authentication.Dto.request.LoginRequest;
import com.security.demo.Authentication.Dto.response.LoginResponse;
import com.security.demo.Authentication.Dto.response.signUpResponse;
import com.security.demo.Entity.User;
import com.security.demo.Entity.refreshToken;
import com.security.demo.Repository.RoleRepository;
import com.security.demo.Repository.UserRepo;
import com.security.demo.Util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepo;
    private final refreshTokenService refreshTokenService;

    @TrackExecution
    public LoginResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
        );
        UserDetail user = (UserDetail) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);
        refreshToken refreshTokens = refreshTokenService.createRefreshToken(user.getEmail());


        return new LoginResponse(token, refreshTokens.getRefreshToken(), user.getId());
    }


    public @Nullable signUpResponse signup(LoginRequest signupRequest) {
        User user = userRepo.findByEmail(signupRequest.getEmail()).orElse(null);
        if (user != null) throw new IllegalArgumentException("User already exists");

        user = userRepo.save(User.builder()
                .email(signupRequest.getEmail())
                .password(passwordEncoder.encode(signupRequest.getPassword()))
                .roles(Set.of(roleRepo.findById(1L).get()))
                .build());
        User savedUser = userRepo.save(user);
        UserDetail userDetail = new UserDetail(savedUser);

        return new signUpResponse(userDetail.getId(), savedUser.getEmail());
    }
}
