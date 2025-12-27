package com.example.instagram_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    private String email;
    private String password;
}

/*
is equivalent to writing this manually 👇
public class LoginRequest {

    private String email;
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
 */


/*
    DTO = Data Transfer Object

    A DTO is a simple object whose only job is to carry data between layers (usually client <---> server).

    DTO:
        ❌ No business logic
        ❌ No database annotations
        ✅ Only fields + getters/setters
 */