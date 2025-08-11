package com.tecnics.intranet_portal.models;

import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Table(name="users")
public class JwtRequest {

	@Column(name="email", unique = true, nullable = false)
	private String email;
	
	@Column(name="password_hash", nullable = false)
	private String passwordHash;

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
}
