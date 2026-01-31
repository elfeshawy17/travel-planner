package org.ecommercapp.traveldestinationplanner.auth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.ecommercapp.traveldestinationplanner.auth.dto.AuthResponseDto;
import org.ecommercapp.traveldestinationplanner.auth.dto.LoginRequestDto;
import org.ecommercapp.traveldestinationplanner.auth.dto.RefreshTokenRequestDto;
import org.ecommercapp.traveldestinationplanner.auth.dto.RegisterRequestDto;
import org.ecommercapp.traveldestinationplanner.auth.service.AuthService;
import org.ecommercapp.traveldestinationplanner.shared.dto.ApiResponse;
import org.ecommercapp.traveldestinationplanner.shared.util.ResponseFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final ResponseFactory responseFactory;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponseDto>> register(@Valid @RequestBody RegisterRequestDto dto) {
        return responseFactory.created(authService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponseDto>> login(@Valid @RequestBody LoginRequestDto dto) {
        return responseFactory.ok(authService.login(dto), "Login successful");
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<ApiResponse<AuthResponseDto>> refresh(RefreshTokenRequestDto requestDto) {
        return responseFactory.ok(authService.refreshToken(requestDto));
    }
}