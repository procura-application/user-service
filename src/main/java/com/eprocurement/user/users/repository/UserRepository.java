package com.eprocurement.user.users.repository;

import com.eprocurement.user.users.entity.User;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String>, JpaSpecificationExecutor<User> {
	
	public Optional<User> findByUsername(String username);
	public Optional<User> findByEmail(String email);

}
