package com.meditrack.controller;

import com.meditrack.dto.RegisterRequestDTO;
import com.meditrack.dto.LoginRequestDTO;
import com.meditrack.dto.AppUserDTO;
import com.meditrack.service.AppUserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AppUserService appUserService;

    @PostMapping("/register")
    public ResponseEntity<AppUserDTO> registerUser(@RequestBody RegisterRequestDTO requestDTO) {
        AppUserDTO createdUser = appUserService.registerUser(requestDTO);
        return ResponseEntity.ok(createdUser);
    }

    @PostMapping("/login")
    public ResponseEntity<String> userlogin(@RequestBody LoginRequestDTO loginRequestDTO, HttpServletResponse response) {
//System.out.println("the user detials are "+loginRequestDTO.getLogin()+loginRequestDTO.getPassword());
        String jwttoken = appUserService.loginUser(loginRequestDTO);
        Cookie cookie = new Cookie("access_token", jwttoken);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");
        cookie.setMaxAge(3000 * 60); //expiration time in milliseconds

        response.addCookie(cookie);
        return ResponseEntity.ok(jwttoken);
    }
    @GetMapping("/me")
    public ResponseEntity<AppUserDTO> getCurrentUser(
            @CookieValue(value = "access_token", required = false) String token) {

        if (token == null || token.isEmpty()) {
            return ResponseEntity.status(401).build(); // Not authenticated
        }

        AppUserDTO user = appUserService.getUserFromToken(token);
        if (user == null) {
            return ResponseEntity.status(401).build();
        }

        return ResponseEntity.ok(user);
    }



}
