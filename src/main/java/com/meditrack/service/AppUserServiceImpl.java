package com.meditrack.service;

import com.meditrack.dto.AppUserDTO;
import com.meditrack.dto.LoginRequestDTO;
import com.meditrack.dto.RegisterRequestDTO;
import com.meditrack.entity.AppUser;
import com.meditrack.repository.AppUserRepository;
import com.meditrack.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppUserServiceImpl implements AppUserService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    @Override
    public AppUser saveUser(AppUser user) {
        return appUserRepository.save(user);
    }

    @Override
    public Optional<AppUser> getUserByEmail(String email) {
        return appUserRepository.findByEmail(email);
    }

    @Override
    public Optional<AppUser> getUserByUsername(String username) {
        return appUserRepository.findByUsername(username);
    }

    @Override
    public AppUser getUserById(Long id) {
        return appUserRepository.findById(id).orElse(null);
    }

    @Override
    public AppUserDTO registerUser(RegisterRequestDTO dto) {
        if (appUserRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use!");
        }

        if (appUserRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new RuntimeException("Username already taken!");
        }

        AppUser user = AppUser.builder()
                .email(dto.getEmail())
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();

        AppUser saved = appUserRepository.save(user);

        return AppUserDTO.builder()
                .id(saved.getId())
                .username(saved.getUsername())
                .email(saved.getEmail())
                .build();
    }



    @Override
    public String loginUser(LoginRequestDTO loginDTO) {
        Optional<AppUser> userOpt = appUserRepository.findByUsername(loginDTO.getLogin());


        AppUser user = userOpt.orElseThrow(() -> new RuntimeException("User not found Invalid username or password"));
String res=null;
            if (passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
                 res= jwtUtil.generateToken(user.getUsername());

            }


return res;
    }

    public AppUserDTO getUserFromToken(String token) {
        if (!jwtUtil.validateToken(token)) return null;
        String username = jwtUtil.extractUsername(token);
        AppUser user = getUserByUsername(username)
                .orElse(null); // Optional<AppUser> -> AppUser
        if (user == null) return null;

        // Convert AppUser to DTO
        return AppUserDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .build();
    }


}
