package com.example.demo.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import com.example.demo.dto.request.LoginRequestDto;
import com.example.demo.dto.request.UserRequestDto;
import com.example.demo.dto.response.LoginResponseDto;
import com.example.demo.dto.response.UserResponseDto;

import com.example.demo.entity.User;

import com.example.demo.exception.UnauthorizedException;

import com.example.demo.repository.UserRepository;

import com.example.demo.security.CustomUserDetailsService;
import com.example.demo.security.JwtService;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userservice;

    private final AuthenticationManager authenticationManager;

    private final CustomUserDetailsService userDetailsService;

    private final JwtService jwtService;

    private final UserRepository userRepository;

    // REGISTER
    public UserResponseDto register(UserRequestDto dto) {

        return userservice.createUser(dto);
    }

    // LOGIN
    public LoginResponseDto login(LoginRequestDto dto) {

        try {

            authenticationManager.authenticate(

                    new UsernamePasswordAuthenticationToken(

                            dto.getEmail(),

                            dto.getPassword()
                    )
            );

        } catch (BadCredentialsException ex) {

            throw new UnauthorizedException(
                    "Invalid email or password"
            );
        }

        UserDetails userDetails =

                userDetailsService
                        .loadUserByUsername(dto.getEmail());

        String token =
                jwtService.generateToken(userDetails);

        User user = userRepository
                .findByEmail(dto.getEmail())
                .orElseThrow(() ->
                        new UnauthorizedException("User not found"));

        String fullName =
                user.getFirstName() + " " + user.getLastName();

        System.out.println("FULL NAME: " + fullName);

        return new LoginResponseDto(

                token,

                userDetails.getAuthorities()
                        .iterator()
                        .next()
                        .getAuthority(),

                fullName,

                user.getId()
       
        );
    }
}