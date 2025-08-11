package com.tecnics.intranet_portal.services;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tecnics.intranet_portal.models.Users;
import com.tecnics.intranet_portal.models.UsersTable;
import com.tecnics.intranet_portal.repositories.UsersRepository;
import com.tecnics.intranet_portal.repositories.UsersTableRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class UsersService {
	
	private final UsersRepository userRepo;
	private final UsersTableRepository repository;
	
	@Autowired
	public UsersService(UsersRepository userRepo, UsersTableRepository repository) {
		this.userRepo = userRepo;
		this.repository = repository;
	}
	
	public List<Users> getAllUsers(){
		return userRepo.findAll();
	}
	
	public Optional<Users> getUserById(int id){
		return userRepo.findById(id);
	}

	public UsersTable saveUser(UsersTable user) {
		return repository.save(user);
	}
	
	public Users updateUserById(int id, Users user) {
		Optional<Users> userId = userRepo.findById(id);
		
		if (userId.isPresent()) {
			userId.get().setUserName(user.getUserName());			
			return userRepo.save(userId.get());
		} else {
			throw new EntityNotFoundException("Role with Id " + id + " not found");
		}
	}
	
	
	public Users authenticateUser( String email, String password) {

		Users user = userRepo.findByEmail(email)
				.orElseThrow(() -> new NoSuchElementException("User not found"));

		if (user.getPasswordHash().equals(password)) {
			return user;
		} else {
			throw new IllegalArgumentException("Invalid email or password");
		}
	}
	
}
