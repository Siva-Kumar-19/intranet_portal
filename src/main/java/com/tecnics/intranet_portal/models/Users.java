package com.tecnics.intranet_portal.models;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="users")
public class Users {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name="name", nullable = false)
	private String userName;
	
	@Column(name="email", unique = true, nullable = false)
	private String email;
	
	@Column(name="password_hash", nullable = false)
	private String passwordHash;
	
	@ManyToOne
	@JoinColumn(name="role_id")
	private Roles role;
	
	@ManyToOne
	@JoinColumn(name="department_id")
	private Departments department;
	
	@ManyToOne
	@JoinColumn(name="manager_id", referencedColumnName = "id")
	private Users user;
	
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

	public Roles getRole() {
		return role;
	}

	public void setRole(Roles role) {
		this.role = role;
	}

	public Departments getDepartment() {
		return department;
	}

	public void setDepartment(Departments department) {
		this.department = department;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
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

	@Override
	public String toString() {
		return "Users [id=" + id + ", userName=" + userName + ", email=" + email + ", passwordHash=" + passwordHash
				+ ", role=" + role + ", department=" + department + ", user=" + user + ", createdAt=" + createdAt
				+ ", updatedAt=" + updatedAt + "]";
	}
	
	
}
