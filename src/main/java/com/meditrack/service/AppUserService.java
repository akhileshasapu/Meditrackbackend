package com.meditrack.service;

import com.meditrack.dto.RegisterRequestDTO;
import com.meditrack.dto.LoginRequestDTO;
import com.meditrack.dto.AppUserDTO;
import com.meditrack.entity.AppUser;

import java.util.Optional;

public interface AppUserService {
    AppUser saveUser(AppUser user);
    Optional<AppUser> getUserByEmail(String email);
    Optional<AppUser> getUserByUsername(String username);
    AppUser getUserById(Long id);


    AppUserDTO getUserFromToken(String token);

    AppUserDTO registerUser(RegisterRequestDTO requestDTO);
    String loginUser(LoginRequestDTO loginRequestDTO);
}
