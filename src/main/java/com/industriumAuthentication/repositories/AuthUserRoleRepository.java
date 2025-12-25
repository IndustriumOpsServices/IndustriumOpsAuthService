package com.industriumAuthentication.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.industriumAuthentication.entities.AuthUserRoleEntity;

public interface AuthUserRoleRepository extends JpaRepository<AuthUserRoleEntity, Long> {

}
