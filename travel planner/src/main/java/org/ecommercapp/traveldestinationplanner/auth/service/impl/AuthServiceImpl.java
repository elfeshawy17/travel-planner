package org.ecommercapp.traveldestinationplanner.auth.service.impl;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.ecommercapp.traveldestinationplanner.auth.dto.AuthResponseDto;
import org.ecommercapp.traveldestinationplanner.auth.dto.LoginRequestDto;
import org.ecommercapp.traveldestinationplanner.auth.dto.RefreshTokenRequestDto;
import org.ecommercapp.traveldestinationplanner.auth.dto.RegisterRequestDto;
import org.ecommercapp.traveldestinationplanner.auth.service.AuthService;
import org.ecommercapp.traveldestinationplanner.security.JwtService;
import org.ecommercapp.traveldestinationplanner.shared.exception.custom.InvalidTokenException;
import org.ecommercapp.traveldestinationplanner.user.entity.User;
import org.ecommercapp.traveldestinationplanner.user.repo.UserRepo;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponseDto register(RegisterRequestDto requestDto) {
        if (isEmailAlreadyExists(requestDto.getEmail())) {
            throw new EntityExistsException("Email is already exists");
        }

        User user = User
                .builder()
                .name(requestDto.getName())
                .email(requestDto.getEmail())
                .password(passwordEncoder.encode(requestDto.getPassword()))
                .build();

        userRepo.save(user);

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        return AuthResponseDto
                .builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .role(user.getRole().name())
                .build();
    }

    @Override
    public AuthResponseDto login(LoginRequestDto requestDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        requestDto.getEmail(),
                        requestDto.getPassword()
                )
        );

        User user = userRepo.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new EntityNotFoundException("User " + requestDto.getEmail() + "Not Found"));

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        return AuthResponseDto
                .builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .role(user.getRole().name())
                .build();
    }

    public AuthResponseDto refreshToken(RefreshTokenRequestDto requestDto) {
        String refreshToken = requestDto.getRefreshToken();
        String userEmail = jwtService.extractUsername(refreshToken);
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new EntityNotFoundException("User " + userEmail + "Not Found"));

        if (!jwtService.isTokenValid(refreshToken, user)) {
            throw new InvalidTokenException("Refresh token is invalid");
        }

        String newAccessToken = jwtService.generateAccessToken(user);
        return AuthResponseDto
                .builder()
                .accessToken(newAccessToken)
                .refreshToken(refreshToken)
                .role(user.getRole().name())
                .build();
    }

    private boolean isEmailAlreadyExists(String email) {
        return userRepo.existsByEmail(email);
    }
}