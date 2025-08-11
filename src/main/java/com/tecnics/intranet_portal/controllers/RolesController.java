package com.tecnics.intranet_portal.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tecnics.intranet_portal.models.Roles;
import com.tecnics.intranet_portal.services.RolesService;

@RestController
@CrossOrigin("*")
@RequestMapping("/roles")
public class RolesController {

	private final RolesService rolesService;
	
	@Autowired
	public RolesController(RolesService rolesService) {
		this.rolesService = rolesService;
	}
	
	@GetMapping("/")
	public List<Roles> getAllRoles(){
		return rolesService.getAllRoles();
	}
	
	@GetMapping("/{id}")
	public Optional<Roles> getRoleById(@PathVariable int id) {
		return rolesService.getRoleById(id);
	}
	
	@PostMapping("/")
	public Roles saveRole(@RequestBody Roles role) {
		return rolesService.saveRole(role);
	}
	
	@PutMapping("/{id}")
	public Roles updateRoleById(@PathVariable int id, @RequestBody Roles role){
		return rolesService.updateRoleById(id, role.getRoleName());
	}
	
	@DeleteMapping("/{id}")
	public void deleteRoleById(@PathVariable int id) {
		rolesService.deleteRoleById(id);
	}
	
}
