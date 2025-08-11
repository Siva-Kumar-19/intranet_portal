package com.tecnics.intranet_portal.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tecnics.intranet_portal.models.Departments;
import com.tecnics.intranet_portal.services.DepartmentsService;

@RestController
@CrossOrigin("*")
@RequestMapping("/dept")
public class DepartmentsController {

	private final DepartmentsService departmentsService;
	
	@Autowired
	public DepartmentsController(DepartmentsService departmentsService) {
		this.departmentsService = departmentsService;
	}
	
	@GetMapping("/")
	public List<Departments> getAllDepartments(){
		return departmentsService.getAllDepartments();
	}
	
	@GetMapping("/{id}")
	public Optional<Departments> getDepartmentById(@PathVariable int id){
		return departmentsService.getDepartmentById(id);
	}
	
	@PostMapping("/")
	public Departments saveDepartment(@RequestBody Departments department) {
		return departmentsService.saveDepartment(department);
	}
	
	@PutMapping("/{id}")
	public Departments updateDepartmentById(@PathVariable int id, @RequestBody Departments dept) {
		return departmentsService.updateDepartmentById(id, dept.getDepartmentName());
	}
	
	@DeleteMapping("/{id}")
	public void deleteDepartmentById(@PathVariable int id) {
		departmentsService.deleteDepartmentById(id);
	}
}
