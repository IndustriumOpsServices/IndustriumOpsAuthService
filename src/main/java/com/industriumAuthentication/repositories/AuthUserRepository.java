package com.industriumAuthentication.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.industriumAuthentication.entities.AuthUserEntity;

@Repository
public interface AuthUserRepository extends JpaRepository<AuthUserEntity, Long> {
	Optional<AuthUserEntity> findByUsername(String username);
}
