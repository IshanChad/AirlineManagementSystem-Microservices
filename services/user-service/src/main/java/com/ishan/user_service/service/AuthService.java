package com.ishan.user_service.service;

import com.ishan.payload.dto.UserDTO;
import com.ishan.payload.response.AuthResponse;

public interface AuthService {
    AuthResponse login(String email, String password) throws Exception;
    AuthResponse signup(UserDTO req) throws Exception;
}
