package com.tecnics.intranet_portal.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tecnics.intranet_portal.models.Roles;
import com.tecnics.intranet_portal.repositories.RolesRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class RolesService {
	
	private final RolesRepository rolesRepo;

	@Autowired
	public RolesService(RolesRepository rolesRepo) {
		this.rolesRepo = rolesRepo;
	}
	
	public List<Roles> getAllRoles(){
		return rolesRepo.findAll();
	}
	
	public Optional<Roles> getRoleById(int id) {
		return rolesRepo.findById(id);
	}
	
	public Roles saveRole(Roles role) {
		return rolesRepo.save(role);
	}
	
	public Roles updateRoleById(int id, String name) {
		Optional<Roles> roleId = rolesRepo.findById(id);
		
		if(roleId.isPresent()) {
			roleId.get().setRoleName(name);
			return rolesRepo.save(roleId.get());
		} else {
			throw new EntityNotFoundException("Role with Id " + id + " not found");
		}
	
	}
	
	public void deleteRoleById(int id) {
		rolesRepo.deleteById(id);
	}
}
