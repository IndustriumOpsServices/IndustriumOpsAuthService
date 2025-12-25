package com.industriumAuthentication.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.industriumAuthentication.entities.AuthLoginAttemptEntity;

public interface AuthLoginAttemptRepository extends JpaRepository<AuthLoginAttemptEntity, Long>{

}
