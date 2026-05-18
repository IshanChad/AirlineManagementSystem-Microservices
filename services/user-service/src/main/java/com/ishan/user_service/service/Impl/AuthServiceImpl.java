package com.ishan.user_service.service.Impl;

import java.time.LocalDateTime;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import com.ishan.user_service.mapper.UserMapper;
import com.ishan.user_service.config.JwtProvider;
import com.ishan.enums.UserRole;
import com.ishan.payload.dto.UserDTO;
import com.ishan.payload.response.AuthResponse;
import com.ishan.user_service.model.User;
import com.ishan.user_service.repository.UserRepository;
import com.ishan.user_service.service.AuthService;
import com.ishan.user_service.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;
        private final JwtProvider jwtProvider;
        private final CustomUserDetailsService customUserDetailsService;

        /*
         * 1) check if email already exists,
         * 2) encrypt password using BCrypt
         * 3) create new user
         * 4) assign jwt token to user
         * 5) return token and user information
         */

        @Override
        public AuthResponse signup(UserDTO req) throws Exception {
                if (userRepository.existsByEmail(req.getEmail())) {
                        throw new Exception("User already exists");
                }

                if (req.getRole() == UserRole.ROLE_SYSTEM_ADMIN) {
                        throw new Exception("You cannot sign up system admins!");
                }

                User newUser = User.builder()
                                .email(req.getEmail())
                                .password(passwordEncoder.encode(req.getPassword()))
                                .fullName(req.getFullName())
                                .phone(req.getPhone())
                                .role(req.getRole())
                                .createdAt(LocalDateTime.now())
                                .updatedAt(LocalDateTime.now())
                                .lastLogin(LocalDateTime.now())
                                .build();

                User savedUser = userRepository.save(newUser);

                Authentication authentication = new UsernamePasswordAuthenticationToken(
                                savedUser.getEmail(), savedUser.getPassword());

                String jwt = jwtProvider.generateToken(
                                authentication, savedUser.getId());

                AuthResponse response = new AuthResponse();
                response.setJwt(jwt);
                response.setUser(UserMapper.toDTO(savedUser));
                response.setTitle("Welcome " + savedUser.getFullName());
                response.setMessage("User created successfully");
                response.setStatus("201");
                return response;
        }

        /*
         * 1) Load user by email
         * 2) compare password with BCrypt
         * 3) update last login time
         * 4) generate jwt token
         * 5) return token and user information
         */
        @Override
        public AuthResponse login(String email, String password) {
                Authentication authentication = authenticate(email, password);

                User user = userRepository.findByEmail(email)
                                .orElseThrow(() -> new BadCredentialsException("User not found with email: " + email));
                user.setLastLogin(LocalDateTime.now());
                userRepository.save(user);

                String jwt = jwtProvider.generateToken(authentication, user.getId());

                AuthResponse response = new AuthResponse();
                response.setJwt(jwt);
                response.setUser(UserMapper.toDTO(user));
                response.setTitle("Welcome " + user.getFullName());
                response.setMessage("User logged in successfully");
                response.setStatus("200");
                return response;
        }

        private Authentication authenticate(String email, String password) {

                UserDetails userDetails = customUserDetailsService.loadUserByUsername(email);

                if (!passwordEncoder.matches(password, userDetails.getPassword())) {
                        throw new BadCredentialsException("Invalid password");
                }
                return new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities());
        }

}