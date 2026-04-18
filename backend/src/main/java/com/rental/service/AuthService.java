package com.rental.service;

import com.rental.dto.AuthResponse;
import com.rental.dto.LoginRequest;
import com.rental.dto.RegisterRequest;
import com.rental.entity.*;
import com.rental.repository.*;
import com.rental.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final TenantRepository tenantRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @Transactional
    public AuthResponse register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail()))
            throw new IllegalArgumentException("Email already registered");

        Role role = roleRepository.findByName(Role.RoleName.valueOf(req.getRole()))
                .orElseThrow(() -> new IllegalArgumentException("Invalid role"));

        User user = User.builder()
                .fullName(req.getFullName())
                .email(req.getEmail())
                .phone(req.getPhone())
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .role(role)
                .build();
        userRepository.save(user);

        if (role.getName() == Role.RoleName.TENANT) {
            tenantRepository.save(Tenant.builder().user(user).build());
        }

        String token = jwtUtils.generateToken(user.getEmail(), role.getName().name());
        return new AuthResponse(token, user.getEmail(), role.getName().name(), user.getFullName(), user.getId());
    }

    public AuthResponse login(LoginRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        User user = userRepository.findByEmail(req.getEmail()).orElseThrow();
        String token = jwtUtils.generateToken(user.getEmail(), user.getRole().getName().name());
        return new AuthResponse(token, user.getEmail(), user.getRole().getName().name(), user.getFullName(), user.getId());
    }
}
