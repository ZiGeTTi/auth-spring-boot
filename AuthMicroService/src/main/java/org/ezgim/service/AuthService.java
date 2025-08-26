package org.ezgim.service;


import org.ezgim.UserProfileManager.UserProfileManager;
import org.ezgim.dto.request.CreateUserRequestDto;
import org.ezgim.dto.request.LoginDto;
import org.ezgim.dto.request.ReqisterRequestDto;
import org.ezgim.entity.Auth;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.ezgim.repository.AuthRepository;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthRepository authRepository;
    private final UserProfileManager userProfileManager;

    public Auth Register(ReqisterRequestDto dto) {
        Auth auth = authRepository.save(Auth.builder()
                .username(dto.getUsername())
                .password(dto.getPassword())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .build());
        userProfileManager.createUserProfile(CreateUserRequestDto.builder()
                        .authId(auth.getId())
                        .username(auth.getUsername())
                        .email(auth.getEmail())
                        .phoneNumber(auth.getPhoneNumber())
                .build());
        return auth;
    }

    public String Login(LoginDto dto) {
        return authRepository.existsByUsernameAndPassword(dto.getUsername(), dto.getPassword())
                ? "Login successful"
                : "Invalid username or password";
    }
}
