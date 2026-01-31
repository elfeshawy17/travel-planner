package org.ecommercapp.traveldestinationplanner.auth.service;

import org.ecommercapp.traveldestinationplanner.auth.dto.AuthResponseDto;
import org.ecommercapp.traveldestinationplanner.auth.dto.LoginRequestDto;
import org.ecommercapp.traveldestinationplanner.auth.dto.RefreshTokenRequestDto;
import org.ecommercapp.traveldestinationplanner.auth.dto.RegisterRequestDto;

public interface AuthService {
    AuthResponseDto register(RegisterRequestDto requestDto);
    AuthResponseDto login(LoginRequestDto requestDto);
    AuthResponseDto refreshToken(RefreshTokenRequestDto requestDto);
}