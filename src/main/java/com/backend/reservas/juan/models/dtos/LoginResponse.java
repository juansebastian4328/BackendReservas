package com.backend.reservas.juan.models.dtos;

public class LoginResponse {

    private String token;
    private String refreshToken;
    private String rol;

    public LoginResponse(String token,String refreshToken, String rol) {
        this.token = token;
        this.refreshToken = refreshToken;
        this.rol = rol;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
    
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    
}
