package com.tecnics.intranet_portal.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tecnics.intranet_portal.models.Users;

public interface UsersRepository extends JpaRepository<Users, Integer>{

	Optional<Users> findByEmail(String email);
}
