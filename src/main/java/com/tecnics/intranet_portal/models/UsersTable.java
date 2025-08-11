package com.tecnics.intranet_portal.models;


import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="users")
public class UsersTable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name="name", nullable = false)
	private String userName;
	
	@Column(name="email", unique = true, nullable = false)
	private String email;
	
	@Column(name="password_hash", nullable = false)
	private String passwordHash;
	
	@Column(name="role_id")
	private Integer roleId;
	
	@Column(name="department_id")
	private Integer deptId;
	
	@Column(name="manager_id")
	private Integer managerId;
	
	@Column(name="created_at", columnDefinition = "DATETIME")
	private LocalDateTime createdAt;
	
	@Column(name="updated_at", columnDefinition = "DATETIME")
	private LocalDateTime updatedAt;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public Integer getRoleId() {
		return roleId;
	}

	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public Integer getManagerId() {
		return managerId;
	}

	public void setManagerId(Integer managerId) {
		this.managerId = managerId;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
}
