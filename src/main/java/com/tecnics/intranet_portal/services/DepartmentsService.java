package com.tecnics.intranet_portal.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tecnics.intranet_portal.models.Departments;
import com.tecnics.intranet_portal.repositories.DepartmentsRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DepartmentsService {

	private final DepartmentsRepository departmentsRepo;
	
	@Autowired
	public DepartmentsService(DepartmentsRepository departmentsRepo) {
		this.departmentsRepo = departmentsRepo;
	}
	
	public List<Departments> getAllDepartments(){
		return departmentsRepo.findAll();
	}
	
	public Optional<Departments> getDepartmentById(int id){
		return departmentsRepo.findById(id);
	}
	
	public Departments saveDepartment(Departments department) {
		return departmentsRepo.save(department);
	}
	
	public Departments updateDepartmentById(int id, String name) {
		Optional<Departments> dmtId = departmentsRepo.findById(id);
		
		if (dmtId.isPresent()) {
			dmtId.get().setDepartmentName(name);
			return departmentsRepo.save(dmtId.get());
		}else {
			throw new EntityNotFoundException("Department with Id " + id + " not found");
		}
	}
	
	public void deleteDepartmentById(int id) {
		departmentsRepo.deleteById(id);
	}
}
