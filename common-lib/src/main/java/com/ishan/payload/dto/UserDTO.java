package com.ishan.payload.dto;

import com.ishan.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String username;
    private String fullName;
    private String phone;
    private String email;
    private String password; // used only on signup input, never returned in responses
    private UserRole role;
}
