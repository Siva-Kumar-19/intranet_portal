package com.tecnics.intranet_portal.controllers;

import java.util.Collections;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tecnics.intranet_portal.jwt.JwtTokenUtil;
import com.tecnics.intranet_portal.models.JwtRequest;
import com.tecnics.intranet_portal.models.JwtResponse;
import com.tecnics.intranet_portal.models.Users;
import com.tecnics.intranet_portal.services.UsersService;

@RestController
@CrossOrigin("*")
public class AuthController {

	private final UsersService usersService;
	private final JwtTokenUtil jwtTokenUtil;
	
	@Autowired
    public AuthController(UsersService usersService, JwtTokenUtil jwtTokenUtil) {
        this.usersService = usersService;
        this.jwtTokenUtil = jwtTokenUtil;
    }
	
    @PostMapping("/authenticate")
    public ResponseEntity<?> authenticate(@RequestBody JwtRequest authenticationRequest) {
        try {
            Users authenticatedUser = usersService.authenticateUser(authenticationRequest.getEmail(), authenticationRequest.getPasswordHash());

            UserDetails userDetails = new User(
                    authenticatedUser.getEmail(), authenticatedUser.getPasswordHash(), Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
            );

            final String token = jwtTokenUtil.generateToken(userDetails);

            return ResponseEntity.ok(new JwtResponse(token, authenticatedUser));
        } catch (IllegalArgumentException | NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
