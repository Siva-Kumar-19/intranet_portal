package com.tecnics.intranet_portal.models;

public class JwtResponse {

	private final String token;
    private final Users user;

    public JwtResponse(String token, Users user) {
        this.token = token;
        this.user = user;
    }

    public String getToken() {
        return token;
    }

    public Users getUser() {
        return user;
    }
}
