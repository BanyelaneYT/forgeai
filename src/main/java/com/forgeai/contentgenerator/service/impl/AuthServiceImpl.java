package com.forgeai.contentgenerator.service.impl;

import com.forgeai.contentgenerator.dto.request.LoginRequest;
import com.forgeai.contentgenerator.dto.request.RegisterRequest;
import com.forgeai.contentgenerator.dto.response.AuthResponse;
import com.forgeai.contentgenerator.entity.User;
import com.forgeai.contentgenerator.repository.UserRepository;
import com.forgeai.contentgenerator.service.interfaces.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Inyección por constructor (mejor práctica)
    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }

        User user = new User(
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                request.getFullName()
        );

        User savedUser = userRepository.save(user);

        // Por ahora devolvemos un token falso. Luego implementamos JWT real.
        String fakeToken = "token-temporal-" + savedUser.getId();

        return new AuthResponse(
                fakeToken,
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail()
        );
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        if (!user.getActive()) {
            throw new RuntimeException("Usuario desactivado");
        }

        // Token temporal (después lo cambiamos por JWT)
        String fakeToken = "token-temporal-" + user.getId();

        return new AuthResponse(
                fakeToken,
                user.getId(),
                user.getFullName(),
                user.getEmail()
        );
    }
}