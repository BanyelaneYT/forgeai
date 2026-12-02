package com.forgeai.contentgenerator.service.interfaces;

import com.forgeai.contentgenerator.dto.request.LoginRequest;
import com.forgeai.contentgenerator.dto.request.RegisterRequest;
import com.forgeai.contentgenerator.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}