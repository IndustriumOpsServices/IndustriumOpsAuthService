package com.industriumAuthentication.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.industriumAuthentication.entities.AuthRoleEntity;

public interface AuthRoleRepository extends JpaRepository<AuthRoleEntity, Long>{

}
