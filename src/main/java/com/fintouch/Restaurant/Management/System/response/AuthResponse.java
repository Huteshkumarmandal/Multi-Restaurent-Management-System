package com.fintouch.Restaurant.Management.System.response;

import com.fintouch.Restaurant.Management.System.model.USER_ROLE;
import lombok.Data;

@Data
public class AuthResponse {
    private String jwt;
    private String message;

    private USER_ROLE role;
}
