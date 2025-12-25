package com.industriumAuthentication.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.industriumAuthentication.entities.AuthRolePermissionEntity;

public interface AuthRolePermissionRepository extends JpaRepository<AuthRolePermissionEntity, Long>{

}
