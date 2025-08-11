package com.tecnics.intranet_portal.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tecnics.intranet_portal.models.Users;
import com.tecnics.intranet_portal.models.UsersTable;
import com.tecnics.intranet_portal.services.UsersService;


@RestController
@CrossOrigin("*")
@RequestMapping("/users")
public class UsersController {

	private final UsersService usersService;
	
	@Autowired
	public UsersController(UsersService usersService) {
		this.usersService = usersService;
	}
	
	@GetMapping("/")
	public List<Users> getAllUsers(){
		return usersService.getAllUsers();
	}
	
	@GetMapping("/{id}")
	public Optional<Users> getUserById(@PathVariable int id){
		return usersService.getUserById(id);
	}
	
	@PostMapping("/")
	public UsersTable saveUser(@RequestBody UsersTable user) {
		return usersService.saveUser(user);
	}
	
	@PutMapping("/{id}")
	public Users updateUserById(@PathVariable int id, @RequestBody Users user) {
		return usersService.updateUserById(id, user);
	}
	
	
	public Users authenticateUser(@RequestParam("email") String email,
			@RequestParam("password") String password) {
		return usersService.authenticateUser(email, password);
	}
}
