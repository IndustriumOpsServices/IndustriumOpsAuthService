package com.industriumAuthentication.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.industriumAuthentication.entities.AuthPermissionEntity;

public interface AuthPermissionRepository extends JpaRepository<AuthPermissionEntity, Long>{

}
