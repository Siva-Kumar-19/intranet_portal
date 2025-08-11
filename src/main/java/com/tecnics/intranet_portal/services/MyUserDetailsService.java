package com.tecnics.intranet_portal.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.tecnics.intranet_portal.models.Users;
import com.tecnics.intranet_portal.repositories.UsersRepository;

@Service
public class MyUserDetailsService implements UserDetailsService{
	
	@Autowired
    private UsersRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Users> userOptional = userRepository.findByEmail(username);
        
        Users user = userOptional.orElseThrow(() ->
            new UsernameNotFoundException("User not found with email: " + username));
        
        return User.builder()
                .username(username)
                .password(null)
                .roles("ROLE_USER")
                .build();
    }
}
